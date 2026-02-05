package com.cherry.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author cherry
 */
@Data
public class UserVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String token;
    
    private Long id;

    /**
     * 登录账号（唯一）
     */
    private String account;
    
    
    /**
     * 手机号
     */
    private String mobile;

    /**
     * 昵称
     */
    private String nickname;
    

    /**
     * 性别，1:男 0:女 2:保密
     */
    private Integer sex;

    /**
     * 用户头像
     */
    private String face;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 生日
     */
    private LocalDate birthday;

    /**
     * 国家
     */
    private String country;

    /**
     * 省份
     */
    private String province;

    /**
     * 城市
     */
    private String city;
    

    /**
     * 我的一句话签名
     */
    private String signature;

    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
}
