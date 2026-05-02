package com.github.framework.server.shared.domain.po;

import com.github.framework.server.shared.entity.IUser;

import java.util.Set;

public class UserPO extends BasePO implements IUser {
    private static final long serialVersionUID = 1L;

    private String id;
    private String userName;
    private String password;
    private Set<String> roleids;

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String getUserName() {
        return userName;
    }

    @Override
    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public Set<String> getRoleids() {
        return roleids;
    }

    @Override
    public void setRoleids(Set<String> roleids) {
        this.roleids = roleids;
    }

    @Override
    public Set<String> queryAccessUris() {
        return null;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
