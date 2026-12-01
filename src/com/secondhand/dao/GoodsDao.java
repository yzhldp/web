// 文件路径：src/com/secondhand/dao/GoodsDao.java
package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.secondhand.entity.Goods;
import com.secondhand.util.JdbcUtil;

/**
 * 商品数据访问类，负责 t_goods 表的增删改查
 */
public class GoodsDao {

    /**
     * 前台商品列表：只显示上架商品，可按分类和关键词筛选
     */
    public List<Goods> findList(int categoryId, String keyword) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT g.*, c.name AS category_name, u.nickname AS nickname ");
        sql.append("FROM t_goods g ");
        sql.append("LEFT JOIN t_category c ON g.category_id = c.id ");
        sql.append("LEFT JOIN t_user u ON g.user_id = u.id ");
        sql.append("WHERE g.status = 0 ");

        List<Object> params = new ArrayList<Object>();
        if (categoryId > 0) {
            sql.append("AND g.category_id = ? ");
            params.add(Integer.valueOf(categoryId));
        }
        if (keyword != null && !keyword.isEmpty()) {
            sql.append("AND g.title LIKE ? ");
            params.add("%" + keyword + "%");
        }
        sql.append("ORDER BY g.create_time DESC");

        List<Goods> list = new ArrayList<Goods>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toGoods(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 根据编号查询商品（商品详情页使用，不限制状态）
     */
    public Goods findById(int id) {
        String sql = "SELECT g.*, c.name AS category_name, u.nickname AS nickname "
                + "FROM t_goods g "
                + "LEFT JOIN t_category c ON g.category_id = c.id "
                + "LEFT JOIN t_user u ON g.user_id = u.id "
                + "WHERE g.id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return toGoods(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return null;
    }

    /**
     * 查询某个用户发布的全部商品（我的商品）
     */
    public List<Goods> findByUserId(int userId) {
        String sql = "SELECT g.*, c.name AS category_name, u.nickname AS nickname "
                + "FROM t_goods g "
                + "LEFT JOIN t_category c ON g.category_id = c.id "
                + "LEFT JOIN t_user u ON g.user_id = u.id "
                + "WHERE g.user_id = ? "
                + "ORDER BY g.create_time DESC";
        List<Goods> list = new ArrayList<Goods>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toGoods(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 后台商品列表：显示全部商品，可按标题搜索
     */
    public List<Goods> adminList(String keyword) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT g.*, c.name AS category_name, u.nickname AS nickname ");
        sql.append("FROM t_goods g ");
        sql.append("LEFT JOIN t_category c ON g.category_id = c.id ");
        sql.append("LEFT JOIN t_user u ON g.user_id = u.id ");
        sql.append("WHERE 1 = 1 ");
        if (keyword != null && !keyword.isEmpty()) {
            sql.append("AND g.title LIKE ? ");
        }
        sql.append("ORDER BY g.create_time DESC");

        List<Goods> list = new ArrayList<Goods>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            if (keyword != null && !keyword.isEmpty()) {
                ps.setString(1, "%" + keyword + "%");
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toGoods(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 新增商品
     */
    public int insert(Goods goods) {
        String sql = "INSERT INTO t_goods(user_id, category_id, title, price, cover, content, status) VALUES(?,?,?,?,?,?,?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goods.getUserId().intValue());
            ps.setInt(2, goods.getCategoryId().intValue());
            ps.setString(3, goods.getTitle());
            ps.setBigDecimal(4, goods.getPrice());
            ps.setString(5, goods.getCover());
            ps.setString(6, goods.getContent());
            ps.setInt(7, goods.getStatus() == null ? 0 : goods.getStatus().intValue());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 修改商品状态（只能修改自己发布的商品）
     */
    public int updateStatus(int id, int status, int userId) {
        String sql = "UPDATE t_goods SET status = ? WHERE id = ? AND user_id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, status);
            ps.setInt(2, id);
            ps.setInt(3, userId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 删除商品，同时删除它的留言和收藏记录
     */
    public int deleteById(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement("DELETE FROM t_message WHERE goods_id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();

            ps = conn.prepareStatement("DELETE FROM t_favorite WHERE goods_id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();

            ps = conn.prepareStatement("DELETE FROM t_goods WHERE id = ?");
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
     * 统计全部商品数量
     */
    public int countAllGoods() {
        return countBySql("SELECT COUNT(*) FROM t_goods");
    }

    /**
     * 统计已成交商品数量
     */
    public int countDealGoods() {
        return countBySql("SELECT COUNT(*) FROM t_goods WHERE status = 1");
    }

    /**
     * 统计某个分类下的商品数量
     */
    public int countByCategory(int categoryId) {
        String sql = "SELECT COUNT(*) FROM t_goods WHERE category_id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, categoryId);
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
     * 执行只有一个统计结果的 SQL
     */
    private int countBySql(String sql) {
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
     * 把结果集当前行转换成 Goods 对象
     */
    private Goods toGoods(ResultSet rs) throws SQLException {
        Goods goods = new Goods();
        goods.setId(rs.getInt("id"));
        goods.setUserId(rs.getInt("user_id"));
        goods.setCategoryId(rs.getInt("category_id"));
        goods.setTitle(rs.getString("title"));
        goods.setPrice(rs.getBigDecimal("price"));
        goods.setCover(rs.getString("cover"));
        goods.setContent(rs.getString("content"));
        goods.setStatus(rs.getInt("status"));
        Timestamp ts = rs.getTimestamp("create_time");
        if (ts != null) {
            goods.setCreateTime(new java.util.Date(ts.getTime()));
        }
        goods.setCategoryName(rs.getString("category_name"));
        goods.setNickname(rs.getString("nickname"));
        return goods;
    }
}
