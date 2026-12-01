// 文件路径：src/com/secondhand/entity/Category.java
package com.secondhand.entity;

/**
 * 商品分类实体类，对应表 t_category
 */
public class Category {

    private Integer id;     // 分类编号
    private String name;    // 分类名称
    private Integer sort;   // 排序号

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }
}
