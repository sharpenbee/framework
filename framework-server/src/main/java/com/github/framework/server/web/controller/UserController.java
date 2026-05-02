package com.github.framework.server.web.controller;

import com.github.framework.server.exception.BusinessException;
import com.github.framework.server.shared.domain.dto.UpdatePasswordDTO;
import com.github.framework.server.shared.domain.vo.ResponseVO;
import com.github.framework.server.shared.service.IUserService;
import com.github.framework.server.web.AbstractController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController extends AbstractController {

    @Autowired
    private IUserService userService;

    @PostMapping("/updatePassword")
    public ResponseVO<String> updatePassword(@RequestBody UpdatePasswordDTO updatePasswordDTO) {
        try {
            userService.updatePassword(updatePasswordDTO);
            return returnSuccess("密码修改成功");
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("密码修改失败：" + e.getMessage());
        }
    }
}
