package org.example.sass.vo;

import lombok.Builder;
import lombok.Data;

/**
 * @author Baolai.Lin
 * @version 1.0
 * @date 2025/5/25
 */
@Data
@Builder
public class UserInfoRespVO {
    private String company;
    private String companyId;
    private String mobile;
    private String userId;
    private String username;
    private String avatar;
}
