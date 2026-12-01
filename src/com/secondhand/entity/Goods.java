// 文件路径：src/com/secondhand/entity/Goods.java
package com.secondhand.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商品实体类，对应表 t_goods
 */
public class Goods {

    private Integer id;              // 商品编号
    private Integer userId;          // 发布者用户编号
    private Integer categoryId;      // 分类编号
    private String title;            // 商品标题
    private BigDecimal price;        // 价格
    private String cover;            // 封面图片路径
    private String content;          // 商品描述
    private Integer status;          // 状态：0上架 1已成交 2下架
    private Date createTime;         // 发布时间

    // 下面两个字段不对应数据库，只在列表页面显示时使用
    private String categoryName;     // 分类名称
    private String nickname;         // 发布者昵称

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
}
