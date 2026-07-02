package com.example.learnSpringJPA;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
public class Comment
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String commentText;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "video_id")
    @JsonManagedReference
    private Video video;

    public Comment() {
    }

    public Comment(int id, String commentText, Video video) {
        this.id = id;
        this.commentText = commentText;
        this.video = video;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }
}
