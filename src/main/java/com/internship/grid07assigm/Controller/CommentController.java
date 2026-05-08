package com.internship.grid07assigm.Controller;

import com.internship.grid07assigm.Model.Comment;
import com.internship.grid07assigm.Repository.CommentRepository;
import com.internship.grid07assigm.Service.CommentService;
import org.hibernate.boot.models.annotations.internal.CommentsAnnotation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Controller
@RequestMapping("/api/addcomment")
public class CommentController
{
    @Autowired
    private CommentService commentservice;

}
