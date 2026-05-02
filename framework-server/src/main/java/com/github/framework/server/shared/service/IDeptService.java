package com.github.framework.server.shared.service;

import com.github.framework.server.shared.domain.dto.DeptDTO;
import com.github.framework.server.shared.domain.dto.UserDeptDTO;
import com.github.framework.server.shared.domain.vo.DeptVO;

import java.util.List;

/**
 * 部门服务接口
 */
public interface IDeptService {

    DeptVO getById(String id);

    List<DeptVO> getAll();

    List<DeptVO> getDeptTree();

    List<DeptVO> getChildrenByParentId(String parentId);

    void save(DeptDTO deptDTO);

    void update(DeptDTO deptDTO);

    void delete(String id);

    void assignUsersToDept(UserDeptDTO userDeptDTO);

    void removeUserFromDept(String userId);

    List<String> getUsersByDeptId(String deptId);

    String getDeptIdByUserId(String userId);

    boolean hasChildren(String id);

    boolean checkCycleReference(String parentId, String id);
}
