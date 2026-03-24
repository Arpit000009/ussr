package com.pro.interceptor;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;
import com.opensymphony.xwork2.ActionContext;

import java.util.Map;

public class RoleBasedInterceptor extends AbstractInterceptor {

    private String allowedRole;

    public void setAllowedRole(String allowedRole) {
        this.allowedRole = allowedRole;
    }

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {

        Map<String, Object> session = ActionContext.getContext().getSession();

        String role = (String) session.get("role");

        if (role == null) {
            return "login"; // not logged in
        }

        if (!role.equals(allowedRole)) {
            return "unauthorized"; // role mismatch
        }

        return invocation.invoke(); // allow request
    }
}