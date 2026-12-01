// 文件路径：src/com/secondhand/entity/Favorite.java
package com.secondhand.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 收藏实体类，对应表 t_favorite
 */
public class Favorite {

    private Integer id;          // 收藏编号
    private Integer userId;      // 用户编号
    private Integer goodsId;     // 商品编号
    private Date createTime;     // 收藏时间

    // 下面的字段不对应数据库，只在“我的收藏”页面显示商品信息时使用
    private String goodsTitle;     // 商品标题
    private String goodsCover;     // 商品封面
    private BigDecimal goodsPrice; // 商品价格
    private Integer goodsStatus;   // 商品状态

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

    public Integer getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(Integer goodsId) {
        this.goodsId = goodsId;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getGoodsTitle() {
        return goodsTitle;
    }

    public void setGoodsTitle(String goodsTitle) {
        this.goodsTitle = goodsTitle;
    }

    public String getGoodsCover() {
        return goodsCover;
    }

    public void setGoodsCover(String goodsCover) {
        this.goodsCover = goodsCover;
    }

    public BigDecimal getGoodsPrice() {
        return goodsPrice;
    }

    public void setGoodsPrice(BigDecimal goodsPrice) {
        this.goodsPrice = goodsPrice;
    }

    public Integer getGoodsStatus() {
        return goodsStatus;
    }

    public void setGoodsStatus(Integer goodsStatus) {
        this.goodsStatus = goodsStatus;
    }
}
