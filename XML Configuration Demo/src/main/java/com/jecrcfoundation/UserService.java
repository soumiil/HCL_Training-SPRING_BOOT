package com.jecrcfoundation;

import java.util.List;
import java.util.Map;

public class UserService {
    Map<Integer, String> usernames;
//    private String usernames;

//    public UserService(Map<Integer, String> usernames) {
//        System.out.println("UserService object created!");
//        this.usernames = usernames;
//    }

    public Map<Integer, String> getUsername() {
        return this.usernames;
    }

    public void init() {
        System.out.println("Post construct phase");
    }

    public void cleanUp(){
        System.out.println("preliminary destroy phase");
    }

}
