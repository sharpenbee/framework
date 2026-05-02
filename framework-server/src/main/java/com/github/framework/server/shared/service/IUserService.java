package com.github.framework.server.shared.service;

import com.github.framework.server.shared.domain.dto.UpdatePasswordDTO;

public interface IUserService {

    void updatePassword(UpdatePasswordDTO updatePasswordDTO);
}
