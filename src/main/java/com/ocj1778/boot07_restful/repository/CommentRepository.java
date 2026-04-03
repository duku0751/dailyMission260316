package com.ocj1778.boot07_restful.repository;

import com.ocj1778.boot07_restful.model.Article;
import com.ocj1778.boot07_restful.model.Comment;
import com.ocj1778.boot07_restful.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    public List<Comment> findAllByArticle(Article article);
    public List<Comment> findAllByMember(Member member);
}
