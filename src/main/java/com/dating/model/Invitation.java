package com.dating.model;

public class Invitation {
    private int senderId;
    private int receiverId;
    private boolean accepted;

    public Invitation(int senderId, int receiverId, boolean accepted) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.accepted = accepted;
    }

    public int getSenderId() { return senderId; }
    public int getReceiverId() { return receiverId; }
    public boolean isAccepted() { return accepted; }
    public void setAccepted(boolean accepted) { this.accepted = accepted; }
}