package com.github.framework.server.shared.service.impl;

import com.github.framework.server.context.UserContext;
import com.github.framework.server.exception.BusinessException;
import com.github.framework.server.shared.domain.dto.UpdatePasswordDTO;
import com.github.framework.server.shared.domain.po.UserPO;
import com.github.framework.server.shared.entity.IUser;
import com.github.framework.server.shared.mapper.UserMapper;
import com.github.framework.server.shared.service.IUserService;
import com.github.framework.util.cryp.MD5Util;
import com.github.framework.util.string.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class UserService implements IUserService {

    @Autowired
    private UserMapper userMapper;

    private static final int PASSWORD_MIN_LENGTH = 8;
    private static final int PASSWORD_MAX_LENGTH = 20;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePassword(UpdatePasswordDTO updatePasswordDTO) {
        if (updatePasswordDTO == null) {
            throw new BusinessException("请求参数不能为空");
        }

        String oldPassword = updatePasswordDTO.getOldPassword();
        String newPassword = updatePasswordDTO.getNewPassword();

        if (StringUtils.isBlank(oldPassword)) {
            throw new BusinessException("旧密码不能为空");
        }
        if (StringUtils.isBlank(newPassword)) {
            throw new BusinessException("新密码不能为空");
        }

        if (newPassword.length() < PASSWORD_MIN_LENGTH || newPassword.length() > PASSWORD_MAX_LENGTH) {
            throw new BusinessException("新密码长度必须在" + PASSWORD_MIN_LENGTH + "到" + PASSWORD_MAX_LENGTH + "位之间");
        }

        IUser currentUser = UserContext.getCurrentUser();
        if (currentUser == null || StringUtils.isBlank(currentUser.getId())) {
            throw new BusinessException("用户未登录或登录已过期");
        }

        String userId = currentUser.getId();
        UserPO userPO = userMapper.selectById(userId);
        if (userPO == null) {
            throw new BusinessException("用户不存在");
        }

        String storedPassword = userPO.getPassword();
        String encryptedOldPassword = MD5Util.md5Encrypt(oldPassword);

        if (!encryptedOldPassword.equals(storedPassword)) {
            throw new BusinessException("旧密码不正确");
        }

        String encryptedNewPassword = MD5Util.md5Encrypt(newPassword);
        if (encryptedNewPassword.equals(storedPassword)) {
            throw new BusinessException("新密码不能与旧密码相同");
        }

        userMapper.updatePassword(userId, encryptedNewPassword);
    }
}
