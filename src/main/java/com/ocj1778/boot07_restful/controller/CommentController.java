package com.ocj1778.boot07_restful.controller;

import com.ocj1778.boot07_restful.dto.ArticleRequest;
import com.ocj1778.boot07_restful.dto.ArticleResponse;
import com.ocj1778.boot07_restful.dto.CommentRequest;
import com.ocj1778.boot07_restful.dto.CommentResponse;
import com.ocj1778.boot07_restful.service.ArticleService;
import com.ocj1778.boot07_restful.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @GetMapping
    public List<CommentResponse> getComments(@RequestParam(name = "articleId", required = false) Long articleId,
                                             @RequestParam(name = "memberId", required = false) Long memberId) {
        if(articleId != null) {
            return commentService.findByArticleId(articleId);
        } else if(memberId != null) {
            return commentService.findByMemberId(memberId);
        } else {
            return commentService.findAll();
        }
    }

    @GetMapping("/{id}")
    public CommentResponse get(@PathVariable("id") Long id) {
        return commentService.findById(id);
    }

    @PutMapping("/{id}")
    public CommentResponse put(@PathVariable("id") Long id, @RequestBody CommentRequest commentRequest) {
        return commentService.update(id, commentRequest);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        commentService.delete(id);
    }
}
