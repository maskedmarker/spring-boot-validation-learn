package org.example.learn.spring.boot.validation.hello.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

/**
 * 传输层
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HobbyDto {

    private Long id;

    @NotBlank(message = "TAG值不能为空")
    private String tag;

    // 爱好描述
    private String description;
}
