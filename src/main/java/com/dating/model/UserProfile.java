package com.dating.model;

public class UserProfile {
    private int id;
    private String username;
    private String keywords;
    private String publicInfo;
    private String privateInfo;

    public UserProfile(int id, String username, String keywords, String publicInfo, String privateInfo) {
        this.id = id;
        this.username = username;
        this.keywords = keywords;
        this.publicInfo = publicInfo;
        this.privateInfo = privateInfo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }
    public String getPublicInfo() { return publicInfo; }
    public void setPublicInfo(String publicInfo) { this.publicInfo = publicInfo; }
    public String getPrivateInfo() { return privateInfo; }
    public void setPrivateInfo(String privateInfo) { this.privateInfo = privateInfo; }
}
