package com.github.framework.server.shared.domain.dto;

import java.util.List;

/**
 * 用户部门分配传输对象
 */
public class UserDeptDTO extends BaseDTO {
    private static final long serialVersionUID = 1L;

    private String deptId;
    private List<String> userIds;

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public List<String> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<String> userIds) {
        this.userIds = userIds;
    }
}
