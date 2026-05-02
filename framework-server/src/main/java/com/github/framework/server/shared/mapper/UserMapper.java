package com.github.framework.server.shared.mapper;

import com.github.framework.server.shared.domain.po.UserPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface UserMapper {

    UserPO selectById(@Param("id") String id);

    int updatePassword(@Param("id") String id, @Param("password") String password);
}
