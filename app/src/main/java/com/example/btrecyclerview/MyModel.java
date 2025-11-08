package com.example.btrecyclerview;

public class MyModel {
    private String name;
    private int number;
    private String status;
    private int avatarResId;

    public MyModel(String name, int number, String status, int avatarResId) {
        this.name = name;
        this.number = number;
        this.status = status;
        this.avatarResId = avatarResId;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public String getStatus() {
        return status;
    }

    public int getAvatarResId() {
        return avatarResId;
    }
}