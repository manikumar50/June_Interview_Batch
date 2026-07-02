package com.example.learnSpringJPA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CommentController
{
    @Autowired
    private VideoRepository videoRepository;
    @Autowired
    private CommentRepo commentRepo;


    @PostMapping("/add/comment")
    public Video postComment(@RequestParam String commentText,
                       @RequestParam int videoId)
    {
        Video video = videoRepository.findById(videoId).get();

        Comment comment = new Comment();
        comment.setCommentText(commentText);

        List<Comment> comments = video.getComments();
        comments.add(comment);

        video.setComments(comments);

        commentRepo.save(comment);
        return videoRepository.save(video);
    }
}
