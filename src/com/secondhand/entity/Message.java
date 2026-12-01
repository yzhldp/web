// 文件路径：src/com/secondhand/entity/Message.java
package com.secondhand.entity;

import java.util.Date;

/**
 * 商品留言实体类，对应表 t_message
 */
public class Message {

    private Integer id;          // 留言编号
    private Integer goodsId;     // 商品编号
    private Integer userId;      // 留言用户编号
    private String content;      // 留言内容
    private Date createTime;     // 留言时间

    // 下面的字段不对应数据库，只在页面显示留言人信息时使用
    private String nickname;     // 留言人昵称
    private String avatar;       // 留言人头像
    private String goodsTitle;   // 商品标题（后台留言管理显示用）

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(Integer goodsId) {
        this.goodsId = goodsId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getGoodsTitle() {
        return goodsTitle;
    }

    public void setGoodsTitle(String goodsTitle) {
        this.goodsTitle = goodsTitle;
    }
}
