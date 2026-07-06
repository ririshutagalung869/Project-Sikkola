package com.kelompok7.classmeettime;

public class ChatMessage {
    private String text;
    private String sender;
    private String time;

    public ChatMessage(String text, String sender, String time) {
        this.text = text;
        this.sender = sender;
        this.time = time;
    }

    public String getText() { return text; }
    public String getSender() { return sender; }
    public String getTime() { return time; }
}