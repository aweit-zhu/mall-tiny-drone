package com.macro.mall.tiny.service;

import com.macro.mall.tiny.domain.AdminUserDetails;

/**
 * 後臺用於管理Service
 * Created by macro on 2020/10/15.
 */
public interface UmsAdminService {
    /**
     * 根據使用者名稱獲取使用者資訊
     */
    AdminUserDetails getAdminByUsername(String username);

    /**
     * 使用者名稱密碼登入
     */
    String login(String username, String password);
}
