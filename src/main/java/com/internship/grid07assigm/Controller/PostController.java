package com.internship.grid07assigm.Controller;


import com.internship.grid07assigm.Model.Comment;
import com.internship.grid07assigm.Model.Post;
import com.internship.grid07assigm.Service.CommentService;
import com.internship.grid07assigm.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@Controller
@RequestMapping("/api/posts")
public class PostController
{
    @Autowired
    private PostService postService;
    @Autowired
    private CommentService commentService;

    @PostMapping
    public Post createPost(@RequestBody Post post)
    {
        return postService.createpost(post);
    }
    @PostMapping("/{postId}/like")
    public String likePost(@PathVariable Long postId)
    {
        return postService.likePost(postId);
    }
    @PostMapping("/{postId}/comment")
    public Comment addcomment(@RequestBody Comment comment,
                              @PathVariable Long postId)
    {
        return commentService.addcomment(postId,comment);
    }
}
