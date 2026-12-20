package com.jobportal.jobportal.dto;

import com.jobportal.jobportal.entity.Application;
import com.jobportal.jobportal.entity.User;

public class ApplicationDetails {

    private Application application;
    private User user;

    public ApplicationDetails() {
    }

    public ApplicationDetails(Application application, User user) {
        this.application = application;
        this.user = user;
    }

    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}