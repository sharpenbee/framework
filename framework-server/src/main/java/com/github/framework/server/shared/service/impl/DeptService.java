package com.github.framework.server.shared.service.impl;

import com.github.framework.server.exception.BusinessException;
import com.github.framework.server.shared.domain.dto.DeptDTO;
import com.github.framework.server.shared.domain.dto.UserDeptDTO;
import com.github.framework.server.shared.domain.po.DeptPO;
import com.github.framework.server.shared.domain.vo.DeptVO;
import com.github.framework.server.shared.mapper.DeptMapper;
import com.github.framework.server.shared.mapper.UserDeptMapper;
import com.github.framework.server.shared.service.IDeptService;
import com.github.framework.util.UUIDUtil;
import com.github.framework.util.string.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 部门服务实现类
 */
@Service
public class DeptService implements IDeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private UserDeptMapper userDeptMapper;

    private static final String TOP_PARENT_ID = "0";

    @Override
    public DeptVO getById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new BusinessException("部门ID不能为空");
        }
        DeptPO deptPO = deptMapper.selectById(id);
        if (deptPO == null) {
            return null;
        }
        return convertToVO(deptPO);
    }

    @Override
    public List<DeptVO> getAll() {
        List<DeptPO> deptPOList = deptMapper.selectAll();
        return convertToVOList(deptPOList);
    }

    @Override
    public List<DeptVO> getDeptTree() {
        List<DeptPO> deptPOList = deptMapper.selectAll();
        return buildDeptTree(deptPOList);
    }

    @Override
    public List<DeptVO> getChildrenByParentId(String parentId) {
        if (StringUtils.isBlank(parentId)) {
            parentId = TOP_PARENT_ID;
        }
        List<DeptPO> deptPOList = deptMapper.selectByParentId(parentId);
        return convertToVOList(deptPOList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(DeptDTO deptDTO) {
        if (deptDTO == null) {
            throw new BusinessException("部门信息不能为空");
        }
        if (StringUtils.isBlank(deptDTO.getDeptName())) {
            throw new BusinessException("部门名称不能为空");
        }

        String parentId = deptDTO.getParentId();
        if (StringUtils.isBlank(parentId)) {
            parentId = TOP_PARENT_ID;
            deptDTO.setParentId(parentId);
        }

        if (!TOP_PARENT_ID.equals(parentId)) {
            DeptPO parentDept = deptMapper.selectById(parentId);
            if (parentDept == null) {
                throw new BusinessException("父部门不存在");
            }
        }

        DeptPO deptPO = convertToPO(deptDTO);
        deptPO.setCreateTime(new Date());
        deptPO.setModifyTime(new Date());

        if (StringUtils.isBlank(deptPO.getId())) {
            deptPO.setId(generateId());
        }

        deptMapper.insert(deptPO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DeptDTO deptDTO) {
        if (deptDTO == null || StringUtils.isBlank(deptDTO.getId())) {
            throw new BusinessException("部门ID不能为空");
        }

        DeptPO existingDept = deptMapper.selectById(deptDTO.getId());
        if (existingDept == null) {
            throw new BusinessException("部门不存在");
        }

        String parentId = deptDTO.getParentId();
        if (parentId != null) {
            if (StringUtils.isBlank(parentId)) {
                parentId = TOP_PARENT_ID;
                deptDTO.setParentId(parentId);
            }

            if (!TOP_PARENT_ID.equals(parentId)) {
                DeptPO parentDept = deptMapper.selectById(parentId);
                if (parentDept == null) {
                    throw new BusinessException("父部门不存在");
                }

                if (checkCycleReference(parentId, deptDTO.getId())) {
                    throw new BusinessException("不能将部门设置为自己的下级部门，会造成循环引用");
                }
            }
        }

        DeptPO deptPO = convertToPO(deptDTO);
        deptPO.setModifyTime(new Date());

        deptMapper.update(deptPO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(String id) {
        if (StringUtils.isBlank(id)) {
            throw new BusinessException("部门ID不能为空");
        }

        DeptPO deptPO = deptMapper.selectById(id);
        if (deptPO == null) {
            throw new BusinessException("部门不存在");
        }

        if (hasChildren(id)) {
            throw new BusinessException("该部门下存在子部门，不能删除");
        }

        int userCount = userDeptMapper.countUsersByDeptId(id);
        if (userCount > 0) {
            throw new BusinessException("该部门下存在用户，不能删除");
        }

        deptMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignUsersToDept(UserDeptDTO userDeptDTO) {
        if (userDeptDTO == null) {
            throw new BusinessException("用户部门分配信息不能为空");
        }
        if (StringUtils.isBlank(userDeptDTO.getDeptId())) {
            throw new BusinessException("部门ID不能为空");
        }
        if (userDeptDTO.getUserIds() == null || userDeptDTO.getUserIds().isEmpty()) {
            throw new BusinessException("用户ID列表不能为空");
        }

        DeptPO deptPO = deptMapper.selectById(userDeptDTO.getDeptId());
        if (deptPO == null) {
            throw new BusinessException("部门不存在");
        }

        userDeptMapper.batchUpdateUserDept(userDeptDTO.getUserIds(), userDeptDTO.getDeptId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeUserFromDept(String userId) {
        if (StringUtils.isBlank(userId)) {
            throw new BusinessException("用户ID不能为空");
        }
        userDeptMapper.removeUserDept(userId);
    }

    @Override
    public List<String> getUsersByDeptId(String deptId) {
        if (StringUtils.isBlank(deptId)) {
            throw new BusinessException("部门ID不能为空");
        }
        return userDeptMapper.selectUserIdsByDeptId(deptId);
    }

    @Override
    public String getDeptIdByUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            throw new BusinessException("用户ID不能为空");
        }
        return userDeptMapper.selectDeptIdByUserId(userId);
    }

    @Override
    public boolean hasChildren(String id) {
        if (StringUtils.isBlank(id)) {
            return false;
        }
        int count = deptMapper.countByParentId(id);
        return count > 0;
    }

    @Override
    public boolean checkCycleReference(String parentId, String id) {
        if (StringUtils.isBlank(parentId) || StringUtils.isBlank(id)) {
            return false;
        }
        if (TOP_PARENT_ID.equals(parentId)) {
            return false;
        }
        if (parentId.equals(id)) {
            return true;
        }
        int count = deptMapper.checkCycleReference(parentId, id);
        return count > 0;
    }

    private List<DeptVO> buildDeptTree(List<DeptPO> deptPOList) {
        if (deptPOList == null || deptPOList.isEmpty()) {
            return new ArrayList<>();
        }

        Map<String, DeptVO> deptMap = new HashMap<>();
        List<DeptVO> rootDepts = new ArrayList<>();

        for (DeptPO deptPO : deptPOList) {
            DeptVO deptVO = convertToVO(deptPO);
            deptMap.put(deptVO.getId(), deptVO);
        }

        for (DeptPO deptPO : deptPOList) {
            DeptVO deptVO = deptMap.get(deptPO.getId());
            String parentId = deptPO.getParentId();

            if (StringUtils.isBlank(parentId) || TOP_PARENT_ID.equals(parentId)) {
                rootDepts.add(deptVO);
            } else {
                DeptVO parentDept = deptMap.get(parentId);
                if (parentDept != null) {
                    parentDept.getChildren().add(deptVO);
                } else {
                    rootDepts.add(deptVO);
                }
            }
        }

        return rootDepts;
    }

    private DeptVO convertToVO(DeptPO deptPO) {
        if (deptPO == null) {
            return null;
        }
        DeptVO deptVO = new DeptVO();
        BeanUtils.copyProperties(deptPO, deptVO);
        return deptVO;
    }

    private List<DeptVO> convertToVOList(List<DeptPO> deptPOList) {
        List<DeptVO> deptVOList = new ArrayList<>();
        if (deptPOList != null && !deptPOList.isEmpty()) {
            for (DeptPO deptPO : deptPOList) {
                deptVOList.add(convertToVO(deptPO));
            }
        }
        return deptVOList;
    }

    private DeptPO convertToPO(DeptDTO deptDTO) {
        if (deptDTO == null) {
            return null;
        }
        DeptPO deptPO = new DeptPO();
        BeanUtils.copyProperties(deptDTO, deptPO);
        return deptPO;
    }

    private String generateId() {
        return UUIDUtil.getUUID();
    }
}
