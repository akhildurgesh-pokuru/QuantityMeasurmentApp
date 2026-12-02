package uc16_jdbc_database;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

// UC16: Tests for ConnectionPool.
class ConnectionPoolTest {

    @Test
    void testInvalidPoolConfigurationThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new ConnectionPool("jdbc:h2:mem:invalid1", "sa", "", 0, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new ConnectionPool("jdbc:h2:mem:invalid2", "sa", "", 5, -1));
        assertThrows(IllegalArgumentException.class,
                () -> new ConnectionPool("jdbc:h2:mem:invalid3", "sa", "", 2, 3));
    }

    @Test
    void testAcquireConnectionAndPoolStatisticsAndClose() throws SQLException {
        String dbName = "pool_test_" + UUID.randomUUID().toString().replace("-", "");
        try (ConnectionPool pool = new ConnectionPool(
                "jdbc:h2:mem:" + dbName + ";DB_CLOSE_DELAY=-1",
                "sa",
                "",
                3,
                1)) {

            try (Connection connection = pool.getConnection()) {
                assertNotNull(connection);
                assertFalse(connection.isClosed());
            }

            String stats = pool.getPoolStatistics();
            assertNotNull(stats);
            assertTrue(stats.contains("Active="));
            assertTrue(stats.contains("Idle="));
            assertTrue(stats.contains("Total="));
        }
    }

    @Test
    void testGetConnectionAfterCloseThrowsDatabaseException() {
        String dbName = "pool_closed_" + UUID.randomUUID().toString().replace("-", "");
        ConnectionPool pool = new ConnectionPool(
                "jdbc:h2:mem:" + dbName + ";DB_CLOSE_DELAY=-1",
                "sa",
                "",
                2,
                1);
        pool.close();

        assertThrows(DatabaseException.class, pool::getConnection);
    }
}
