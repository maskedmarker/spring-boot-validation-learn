package org.example.learn.spring.boot.validation.hello.model;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

/**
 * 基础设施 / 持久层
 * 与数据库表结构一一对应的持久化对象
 * PO/DO : Persistent Object / Data Object
 */
@Data
@Builder
public class UserDo {

    private Long id;

    private String name;

    private String gender;

    private String email;

    private Date createTime;

    private Date updateTime;
}
