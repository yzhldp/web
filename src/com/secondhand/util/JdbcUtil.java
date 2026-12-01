// 文件路径：src/com/secondhand/util/JdbcUtil.java
package com.secondhand.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 数据库连接工具类
 * 负责加载驱动、获取连接、关闭资源
 */
public class JdbcUtil {

    // 数据库驱动类（MySQL 8.0 固定写法）
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    // 数据库连接地址（按课程要求固定）
    private static final String URL = "jdbc:mysql://localhost:3306/db_secondhand?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8";

    // 数据库用户名
    private static final String USERNAME = "root";

    // 数据库密码，请改成自己电脑上 MySQL 的密码
    private static final String PASSWORD = "123456";

    // 类加载时注册驱动，只执行一次
    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    /**
     * 关闭资源（查询时使用）
     */
    public static void close(ResultSet rs, PreparedStatement ps, Connection conn) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        close(ps, conn);
    }

    /**
     * 关闭资源（增删改时使用）
     */
    public static void close(PreparedStatement ps, Connection conn) {
        if (ps != null) {
            try {
                ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
