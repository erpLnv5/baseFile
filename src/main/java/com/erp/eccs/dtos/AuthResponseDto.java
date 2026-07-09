package com.erp.eccs.dtos;

import java.util.Set;

public class AuthResponseDto {
    private long id;
    private String staffId;
    private Set<String> roles;
    private Set<String> permissions;
    private String accessToken;
    private String tokenExpiry;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public Set<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<String> permissions) {
        this.permissions = permissions;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenExpiry() {
        return tokenExpiry;
    }

    public void setTokenExpiry(String tokenExpiry) {
        this.tokenExpiry = tokenExpiry;
    }

    public AuthResponseDto() {
    }

    public AuthResponseDto(long id, String staffId, Set<String> roles, Set<String> permissions, String accessToken, String tokenExpiry) {
        this.id = id;
        this.staffId = staffId;
        this.roles = roles;
        this.permissions = permissions;
        this.accessToken = accessToken;
        this.tokenExpiry = tokenExpiry;
    }

    @Override
    public String toString() {
        return "AuthResponseDto{" +
                "id=" + id +
                ", staffId='" + staffId + '\'' +
                ", roles=" + roles +
                ", permissions=" + permissions +
                ", accessToken='" + accessToken + '\'' +
                ", tokenExpiry='" + tokenExpiry + '\'' +
                '}';
    }
}
