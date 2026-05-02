package com.github.framework.server.web.controller;

import com.github.framework.server.exception.BusinessException;
import com.github.framework.server.shared.domain.dto.DeptDTO;
import com.github.framework.server.shared.domain.dto.UserDeptDTO;
import com.github.framework.server.shared.domain.vo.DeptVO;
import com.github.framework.server.shared.domain.vo.ResponseVO;
import com.github.framework.server.shared.service.IDeptService;
import com.github.framework.server.web.AbstractController;
import com.github.framework.util.string.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门控制器
 */
@RestController
@RequestMapping("/api/dept")
public class DeptController extends AbstractController {

    @Autowired
    private IDeptService deptService;

    @GetMapping("/{id}")
    public ResponseVO<DeptVO> getById(@PathVariable String id) {
        try {
            DeptVO deptVO = deptService.getById(id);
            ResponseVO<DeptVO> response = returnSuccess();
            response.setResult(deptVO);
            return response;
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("获取部门信息失败：" + e.getMessage());
        }
    }

    @GetMapping("/list")
    public ResponseVO<List<DeptVO>> list() {
        try {
            List<DeptVO> deptVOList = deptService.getAll();
            ResponseVO<List<DeptVO>> response = returnSuccess();
            response.setResult(deptVOList);
            return response;
        } catch (Exception e) {
            return returnError("获取部门列表失败：" + e.getMessage());
        }
    }

    @GetMapping("/tree")
    public ResponseVO<List<DeptVO>> tree() {
        try {
            List<DeptVO> deptTree = deptService.getDeptTree();
            ResponseVO<List<DeptVO>> response = returnSuccess();
            response.setResult(deptTree);
            return response;
        } catch (Exception e) {
            return returnError("获取部门树失败：" + e.getMessage());
        }
    }

    @GetMapping("/children/{parentId}")
    public ResponseVO<List<DeptVO>> getChildren(@PathVariable String parentId) {
        try {
            List<DeptVO> children = deptService.getChildrenByParentId(parentId);
            ResponseVO<List<DeptVO>> response = returnSuccess();
            response.setResult(children);
            return response;
        } catch (Exception e) {
            return returnError("获取子部门失败：" + e.getMessage());
        }
    }

    @PostMapping("/save")
    public ResponseVO<String> save(@RequestBody DeptDTO deptDTO) {
        try {
            deptService.save(deptDTO);
            return returnSuccess("部门保存成功");
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("保存部门失败：" + e.getMessage());
        }
    }

    @PostMapping("/update")
    public ResponseVO<String> update(@RequestBody DeptDTO deptDTO) {
        try {
            deptService.update(deptDTO);
            return returnSuccess("部门更新成功");
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("更新部门失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseVO<String> delete(@PathVariable String id) {
        try {
            deptService.delete(id);
            return returnSuccess("部门删除成功");
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("删除部门失败：" + e.getMessage());
        }
    }

    @PostMapping("/assignUsers")
    public ResponseVO<String> assignUsersToDept(@RequestBody UserDeptDTO userDeptDTO) {
        try {
            deptService.assignUsersToDept(userDeptDTO);
            return returnSuccess("用户分配成功");
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("分配用户失败：" + e.getMessage());
        }
    }

    @PostMapping("/removeUser/{userId}")
    public ResponseVO<String> removeUserFromDept(@PathVariable String userId) {
        try {
            deptService.removeUserFromDept(userId);
            return returnSuccess("用户移除成功");
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("移除用户失败：" + e.getMessage());
        }
    }

    @GetMapping("/users/{deptId}")
    public ResponseVO<List<String>> getUsersByDeptId(@PathVariable String deptId) {
        try {
            List<String> userIds = deptService.getUsersByDeptId(deptId);
            ResponseVO<List<String>> response = returnSuccess();
            response.setResult(userIds);
            return response;
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("获取部门用户失败：" + e.getMessage());
        }
    }

    @GetMapping("/userDept/{userId}")
    public ResponseVO<String> getDeptIdByUserId(@PathVariable String userId) {
        try {
            String deptId = deptService.getDeptIdByUserId(userId);
            ResponseVO<String> response = returnSuccess();
            response.setResult(deptId);
            return response;
        } catch (BusinessException e) {
            return returnError(e);
        } catch (Exception e) {
            return returnError("获取用户部门失败：" + e.getMessage());
        }
    }

    @GetMapping("/hasChildren/{id}")
    public ResponseVO<Boolean> hasChildren(@PathVariable String id) {
        try {
            boolean hasChildren = deptService.hasChildren(id);
            ResponseVO<Boolean> response = returnSuccess();
            response.setResult(hasChildren);
            return response;
        } catch (Exception e) {
            return returnError("检查子部门失败：" + e.getMessage());
        }
    }

    @GetMapping("/checkCycle")
    public ResponseVO<Boolean> checkCycleReference(@RequestParam String parentId, @RequestParam String id) {
        try {
            boolean hasCycle = deptService.checkCycleReference(parentId, id);
            ResponseVO<Boolean> response = returnSuccess();
            response.setResult(hasCycle);
            return response;
        } catch (Exception e) {
            return returnError("检查循环引用失败：" + e.getMessage());
        }
    }
}
