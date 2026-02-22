package org.example.sass.vo;

import lombok.Data;

import java.util.List;

/**
 * @author Baolai.Lin
 * @version 1.0
 * @date 2025/6/10
 */
@Data
public class DepartmentRespVO {
    private Integer id;
    private Integer code;
    private String name;
    /**
     * 管理员
     */
    private String manager;
    private List<DepartmentRespVO> children;
}
