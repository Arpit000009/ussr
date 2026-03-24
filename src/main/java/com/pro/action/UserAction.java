package com.pro.action;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ActionSupport;
import com.pro.model.User;
import com.pro.service.UserService;
import com.pro.service.UserServiceImpl;

public class UserAction extends ActionSupport {

    private boolean success;
    private String message;

    private User user = new User();
    UserService userService = new UserServiceImpl();

    public String registerUser() {

        System.out.println("Username: " + user.getUsername());
        System.out.println("Password: " + user.getPassword());

        if (user.getUsername() == null || user.getPassword() == null) {
            success = false;
            message = "Data binding failed!";
            return SUCCESS;
        }

        userService.registerUser(user);
        success = true;
        message = "User registered";

        return SUCCESS;
    }

    public String login() {

        System.out.println("Username: " + user.getUsername());
        System.out.println("Password: " + user.getPassword());

        User dbUser = userService.login(user.getUsername(), user.getPassword());

        if (dbUser != null) {

            HttpSession session = ServletActionContext.getRequest().getSession();
            session.setAttribute("user", dbUser);

            return SUCCESS;  
        }

        return ERROR; 
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
