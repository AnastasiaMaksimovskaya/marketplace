package com.example.user.enums;

public enum TopicEnum {
    USER_REGISTERED("user-registered");

    private String name;

    private TopicEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
