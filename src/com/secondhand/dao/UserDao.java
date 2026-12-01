// 文件路径：src/com/secondhand/dao/UserDao.java
package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.secondhand.entity.User;
import com.secondhand.util.JdbcUtil;

/**
 * 用户数据访问类，负责 t_user 表的增删改查
 */
public class UserDao {

    /**
     * 根据用户名查询用户（登录、注册查重时使用）
     */
    public User findByUsername(String username) {
        String sql = "SELECT * FROM t_user WHERE username = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            if (rs.next()) {
                return toUser(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return null;
    }

    /**
     * 根据编号查询用户
     */
    public User findById(int id) {
        String sql = "SELECT * FROM t_user WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return toUser(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return null;
    }

    /**
     * 新增用户（注册）
     */
    public int insert(User user) {
        String sql = "INSERT INTO t_user(username, password, nickname, avatar, phone, role) VALUES(?,?,?,?,?,?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getNickname());
            ps.setString(4, user.getAvatar());
            ps.setString(5, user.getPhone());
            ps.setInt(6, user.getRole() == null ? 0 : user.getRole().intValue());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 修改个人资料（昵称、手机号、头像）
     */
    public int updateProfile(User user) {
        String sql = "UPDATE t_user SET nickname = ?, phone = ?, avatar = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getNickname());
            ps.setString(2, user.getPhone());
            ps.setString(3, user.getAvatar());
            ps.setInt(4, user.getId().intValue());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 修改密码
     */
    public int updatePassword(int id, String password) {
        String sql = "UPDATE t_user SET password = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, password);
            ps.setInt(2, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 查询所有用户（后台用户管理）
     */
    public List<User> findAll() {
        String sql = "SELECT * FROM t_user ORDER BY create_time DESC";
        List<User> list = new ArrayList<User>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 删除用户，并清理该用户发布的商品、收藏和留言
     */
    public int deleteById(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            conn.setAutoCommit(false);

            // 删除该用户的留言，以及他发布商品下的留言
            ps = conn.prepareStatement("DELETE FROM t_message WHERE user_id = ? OR goods_id IN (SELECT id FROM t_goods WHERE user_id = ?)");
            ps.setInt(1, id);
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();

            // 删除该用户的收藏，以及其他用户对他商品的收藏
            ps = conn.prepareStatement("DELETE FROM t_favorite WHERE user_id = ? OR goods_id IN (SELECT id FROM t_goods WHERE user_id = ?)");
            ps.setInt(1, id);
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();

            // 删除该用户发布的商品
            ps = conn.prepareStatement("DELETE FROM t_goods WHERE user_id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();

            // 最后删除用户
            ps = conn.prepareStatement("DELETE FROM t_user WHERE id = ?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            conn.commit();
            return rows;
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 统计普通用户数量
     */
    public int countNormalUsers() {
        String sql = "SELECT COUNT(*) FROM t_user WHERE role = 0";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return 0;
    }

    /**
     * 统计全部用户数量（含管理员）
     */
    public int countAll() {
        String sql = "SELECT COUNT(*) FROM t_user";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return 0;
    }

    /**
     * 把结果集当前行转换成 User 对象
     */
    private User toUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setNickname(rs.getString("nickname"));
        user.setAvatar(rs.getString("avatar"));
        user.setPhone(rs.getString("phone"));
        user.setRole(rs.getInt("role"));
        Timestamp ts = rs.getTimestamp("create_time");
        if (ts != null) {
            user.setCreateTime(new java.util.Date(ts.getTime()));
        }
        return user;
    }
}
