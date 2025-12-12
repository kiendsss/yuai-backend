package com.yupi.yuaicodemother.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class UserVO implements Serializable {
    /**
     * id
     *
     */
    private Long id;
    /**
     * 账号
     */
    private String userAccount;
    /**
     * 昵称
     */
    private String userName;
    /**
     * 头像
     */
    private String userAvatar;
    /**
     * 用户角色：user/admin
     */
    private String userRole;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    private static final long serialVersionUID = 1L;
}
