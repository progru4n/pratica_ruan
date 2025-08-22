package com.ruan.frameblog.controllers;

import com.ruan.frameblog.models.Comment;
import com.ruan.frameblog.services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path ="/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping(path = "/save")
    private @ResponseBody Comment save(@RequestBody Comment comment) {
        return commentService.send(comment);
    }

    @Cacheable
    @GetMapping(path= "/getAll")
    private @ResponseBody List<Comment> getAll(){
        return commentService.getAll();
    }

    @GetMapping(path= "/get")
    private @ResponseBody Comment getAll(@RequestParam final long id){
        return commentService.get(id);
    }

    @PostMapping(path="/update")
    private @ResponseBody Comment update(@RequestParam final long id, @RequestBody Comment comment){
        return commentService.update(id, comment);

    }
    @DeleteMapping(path="/delete")
    private ResponseEntity<?> delete (@RequestParam long id){

        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
