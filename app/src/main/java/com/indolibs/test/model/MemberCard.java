package com.indolibs.test.model;

public class MemberCard {
    public final String memberId;
    public final String name;
    public final String tier;
    public final String qrCode;

    public MemberCard(String memberId, String name, String tier, String qrCode) {
        this.memberId = memberId;
        this.name = name;
        this.tier = tier;
        this.qrCode = qrCode;
    }
}