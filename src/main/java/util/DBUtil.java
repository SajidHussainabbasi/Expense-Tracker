package util;

import org.apache.commons.dbcp2.BasicDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;

public class DBUtil {
    private static final Logger logger = LoggerFactory.getLogger(DBUtil.class);
    private static final BasicDataSource dataSource = new BasicDataSource();

    static {
        dataSource.setUrl(ConfigReader.get("db.url"));
        dataSource.setUsername(ConfigReader.get("db.user"));
        dataSource.setPassword(ConfigReader.get("db.password"));
        dataSource.setInitialSize(Integer.parseInt(ConfigReader.get("db.pool.size")));

        logger.info("Database connection pool initialized.");
    }

    public static DataSource getDataSource() {
        return dataSource;
    }
}

