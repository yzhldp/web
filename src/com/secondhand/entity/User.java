// 文件路径：src/com/secondhand/entity/User.java
package com.secondhand.entity;

import java.util.Date;

/**
 * 用户实体类，对应表 t_user
 */
public class User {

    private Integer id;          // 用户编号
    private String username;     // 登录账号
    private String password;     // 密码（MD5 32位小写）
    private String nickname;     // 昵称
    private String avatar;       // 头像路径
    private String phone;        // 手机号
    private Integer role;        // 角色：0普通用户 1管理员
    private Date createTime;     // 注册时间

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getRole() {
        return role;
    }

    public void setRole(Integer role) {
        this.role = role;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
