package com.indolibs.test.model;

public class UserProfile {
    public final String username;
    public final String fullName;
    public final String memberTier;

    public UserProfile(String username, String fullName, String memberTier) {
        this.username = username;
        this.fullName = fullName;
        this.memberTier = memberTier;
    }
}