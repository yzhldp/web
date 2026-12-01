// 文件路径：src/com/secondhand/dao/MessageDao.java
package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.secondhand.entity.Message;
import com.secondhand.util.JdbcUtil;

/**
 * 商品留言数据访问类，负责 t_message 表的操作
 */
public class MessageDao {

    /**
     * 新增留言
     */
    public int insert(Message message) {
        String sql = "INSERT INTO t_message(goods_id, user_id, content) VALUES(?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, message.getGoodsId().intValue());
            ps.setInt(2, message.getUserId().intValue());
            ps.setString(3, message.getContent());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 查询某个商品的全部留言，带出留言人昵称和头像
     */
    public List<Message> findByGoodsId(int goodsId) {
        String sql = "SELECT m.*, u.nickname AS nickname, u.avatar AS avatar, g.title AS goods_title "
                + "FROM t_message m "
                + "LEFT JOIN t_user u ON m.user_id = u.id "
                + "LEFT JOIN t_goods g ON m.goods_id = g.id "
                + "WHERE m.goods_id = ? "
                + "ORDER BY m.create_time ASC";
        List<Message> list = new ArrayList<Message>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toMessage(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 查询全部留言（后台留言管理使用）
     */
    public List<Message> findAll() {
        String sql = "SELECT m.*, u.nickname AS nickname, u.avatar AS avatar, g.title AS goods_title "
                + "FROM t_message m "
                + "LEFT JOIN t_user u ON m.user_id = u.id "
                + "LEFT JOIN t_goods g ON m.goods_id = g.id "
                + "ORDER BY m.create_time DESC";
        List<Message> list = new ArrayList<Message>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toMessage(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 删除留言（后台留言管理使用）
     */
    public int deleteById(int id) {
        String sql = "DELETE FROM t_message WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 把结果集当前行转换成 Message 对象
     */
    private Message toMessage(ResultSet rs) throws SQLException {
        Message message = new Message();
        message.setId(rs.getInt("id"));
        message.setGoodsId(rs.getInt("goods_id"));
        message.setUserId(rs.getInt("user_id"));
        message.setContent(rs.getString("content"));
        Timestamp ts = rs.getTimestamp("create_time");
        if (ts != null) {
            message.setCreateTime(new java.util.Date(ts.getTime()));
        }
        message.setNickname(rs.getString("nickname"));
        message.setAvatar(rs.getString("avatar"));
        message.setGoodsTitle(rs.getString("goods_title"));
        return message;
    }
}
