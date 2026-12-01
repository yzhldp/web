// 文件路径：src/com/secondhand/dao/FavoriteDao.java
package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.secondhand.entity.Favorite;
import com.secondhand.util.JdbcUtil;

/**
 * 收藏数据访问类，负责 t_favorite 表的操作
 */
public class FavoriteDao {

    /**
     * 判断某个用户是否已经收藏某个商品
     */
    public boolean exists(int userId, int goodsId) {
        String sql = "SELECT COUNT(*) FROM t_favorite WHERE user_id = ? AND goods_id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, goodsId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return false;
    }

    /**
     * 添加收藏
     */
    public int insert(int userId, int goodsId) {
        String sql = "INSERT INTO t_favorite(user_id, goods_id) VALUES(?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, goodsId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 取消收藏
     */
    public int delete(int userId, int goodsId) {
        String sql = "DELETE FROM t_favorite WHERE user_id = ? AND goods_id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, goodsId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 查询某个用户的收藏列表，并带出商品信息
     */
    public List<Favorite> findByUserId(int userId) {
        String sql = "SELECT f.*, g.title AS goods_title, g.cover AS goods_cover, "
                + "g.price AS goods_price, g.status AS goods_status "
                + "FROM t_favorite f "
                + "LEFT JOIN t_goods g ON f.goods_id = g.id "
                + "WHERE f.user_id = ? "
                + "ORDER BY f.create_time DESC";
        List<Favorite> list = new ArrayList<Favorite>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toFavorite(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 把结果集当前行转换成 Favorite 对象
     */
    private Favorite toFavorite(ResultSet rs) throws SQLException {
        Favorite favorite = new Favorite();
        favorite.setId(rs.getInt("id"));
        favorite.setUserId(rs.getInt("user_id"));
        favorite.setGoodsId(rs.getInt("goods_id"));
        Timestamp ts = rs.getTimestamp("create_time");
        if (ts != null) {
            favorite.setCreateTime(new java.util.Date(ts.getTime()));
        }
        favorite.setGoodsTitle(rs.getString("goods_title"));
        favorite.setGoodsCover(rs.getString("goods_cover"));
        favorite.setGoodsPrice(rs.getBigDecimal("goods_price"));
        favorite.setGoodsStatus(rs.getInt("goods_status"));
        return favorite;
    }
}
