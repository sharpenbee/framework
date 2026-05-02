package com.github.framework.server.shared.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 用户部门关联数据访问层
 */
@Mapper
@Repository
public interface UserDeptMapper {

    int updateUserDept(@Param("userId") String userId, @Param("deptId") String deptId);

    int batchUpdateUserDept(@Param("userIds") List<String> userIds, @Param("deptId") String deptId);

    int removeUserDept(@Param("userId") String userId);

    String selectDeptIdByUserId(@Param("userId") String userId);

    List<String> selectUserIdsByDeptId(@Param("deptId") String deptId);

    int countUsersByDeptId(@Param("deptId") String deptId);
}
