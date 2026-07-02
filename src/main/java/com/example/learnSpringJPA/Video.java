package com.example.learnSpringJPA;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Video
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String videoTitle;

    @OneToMany(mappedBy = "video",
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    @JsonBackReference
    private List<Comment> comments;

    public Video() {
    }

    public Video(int id, String videoTitle, List<Comment> comments) {
        this.id = id;
        this.videoTitle = videoTitle;
        this.comments = comments;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVideoTitle() {
        return videoTitle;
    }

    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments)
    {
        comments.stream()
                .map(cmt -> {
                    cmt.setVideo(this);
                    return cmt;
                }).toList();
    }
}
