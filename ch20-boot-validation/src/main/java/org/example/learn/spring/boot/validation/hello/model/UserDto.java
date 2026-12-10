package org.example.learn.spring.boot.validation.hello.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 传输层
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long id;

    private String name;

    private String gender;

    private String email;

    private Date createTime;

    private Date updateTime;

    private AddressDto address;
}
