// 文件路径：src/com/secondhand/dao/CategoryDao.java
package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.secondhand.entity.Category;
import com.secondhand.util.JdbcUtil;

/**
 * 商品分类数据访问类，负责 t_category 表的增删改查
 */
public class CategoryDao {

    /**
     * 查询全部分类，按排序号升序
     */
    public List<Category> findAll() {
        String sql = "SELECT * FROM t_category ORDER BY sort ASC, id ASC";
        List<Category> list = new ArrayList<Category>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toCategory(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 根据编号查询分类
     */
    public Category findById(int id) {
        String sql = "SELECT * FROM t_category WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return toCategory(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(rs, ps, conn);
        }
        return null;
    }

    /**
     * 新增分类
     */
    public int insert(Category category) {
        String sql = "INSERT INTO t_category(name, sort) VALUES(?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, category.getName());
            ps.setInt(2, category.getSort() == null ? 0 : category.getSort().intValue());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 修改分类
     */
    public int update(Category category) {
        String sql = "UPDATE t_category SET name = ?, sort = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JdbcUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, category.getName());
            ps.setInt(2, category.getSort() == null ? 0 : category.getSort().intValue());
            ps.setInt(3, category.getId().intValue());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtil.close(ps, conn);
        }
        return 0;
    }

    /**
     * 删除分类
     */
    public int deleteById(int id) {
        String sql = "DELETE FROM t_category WHERE id = ?";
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
     * 把结果集当前行转换成 Category 对象
     */
    private Category toCategory(ResultSet rs) throws SQLException {
        Category category = new Category();
        category.setId(rs.getInt("id"));
        category.setName(rs.getString("name"));
        category.setSort(rs.getInt("sort"));
        return category;
    }
}
