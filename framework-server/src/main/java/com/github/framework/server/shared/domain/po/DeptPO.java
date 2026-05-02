package com.github.framework.server.shared.domain.po;

/**
 * 部门持久化对象
 */
public class DeptPO extends BasePO {
    private static final long serialVersionUID = 1L;

    private String id;
    private String parentId;
    private String deptName;
    private String deptCode;
    private Integer sort;
    private String leader;
    private String phone;
    private String email;

    public DeptPO() {
    }

    public DeptPO(String id, String parentId, String deptName, String deptCode) {
        this.id = id;
        this.parentId = parentId;
        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public String getLeader() {
        return leader;
    }

    public void setLeader(String leader) {
        this.leader = leader;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
