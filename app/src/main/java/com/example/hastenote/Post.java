package com.example.hastenote;

import com.google.firebase.Timestamp;

public class Post {
    private String id;
    private String authorEmail;
    private String content;
    private Timestamp timestamp;

    public Post() { }

    public Post(String id, String authorEmail, String content, Timestamp timestamp) {
        this.id = id;
        this.authorEmail = authorEmail;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAuthorEmail() { return authorEmail; }
    public void setAuthorEmail(String authorEmail) { this.authorEmail = authorEmail; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Timestamp getTimestamp() { return timestamp; }
    public void setTimestamp(Timestamp timestamp) { this.timestamp = timestamp; }
}
