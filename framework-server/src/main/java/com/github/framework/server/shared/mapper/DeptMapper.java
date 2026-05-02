package com.github.framework.server.shared.mapper;

import com.github.framework.server.shared.domain.po.DeptPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 部门数据访问层
 */
@Mapper
@Repository
public interface DeptMapper {

    int insert(DeptPO deptPO);

    int update(DeptPO deptPO);

    int deleteById(@Param("id") String id);

    DeptPO selectById(@Param("id") String id);

    List<DeptPO> selectAll();

    List<DeptPO> selectByParentId(@Param("parentId") String parentId);

    List<DeptPO> selectChildrenById(@Param("id") String id);

    int countByParentId(@Param("parentId") String parentId);

    int checkCycleReference(@Param("parentId") String parentId, @Param("id") String id);
}
