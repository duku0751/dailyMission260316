package com.ocj1778.boot07_restful.service;

import com.ocj1778.boot07_restful.dto.ArticleRequest;
import com.ocj1778.boot07_restful.dto.ArticleResponse;
import com.ocj1778.boot07_restful.dto.CommentRequest;
import com.ocj1778.boot07_restful.dto.CommentResponse;
import com.ocj1778.boot07_restful.exception.NotFoundException;
import com.ocj1778.boot07_restful.model.Article;
import com.ocj1778.boot07_restful.model.Comment;
import com.ocj1778.boot07_restful.model.Member;
import com.ocj1778.boot07_restful.repository.ArticleRepository;
import com.ocj1778.boot07_restful.repository.CommentRepository;
import com.ocj1778.boot07_restful.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final ArticleRepository articleRepository;
    private final MemberRepository memberRepository;
    private final CommentRepository commentRepository;

    public CommentResponse create(Long memberId, Long articleId, CommentRequest commentRequest) {
        Member member = memberRepository.findById(memberId).orElseThrow(NotFoundException::new);
        Article article = articleRepository.findById(articleId).orElseThrow(NotFoundException::new);
        Comment comment = Comment.builder()
                .content(commentRequest.getContent())
                .member(member)
                .article(article).build();
        commentRepository.save(comment);
        return mapToCommentResponse(comment);
    }

    public List<CommentResponse> findAll() {
        return commentRepository.findAll()
                .stream()
                .map(this::mapToCommentResponse)
                .toList();
    }

    public List<CommentResponse> findByArticleId(Long articleId) {
        Article article = articleRepository.findById(articleId).orElseThrow(NotFoundException::new);
        return commentRepository.findAllByArticle(article)
                .stream()
                .map(this::mapToCommentResponse)
                .toList();
    }

    public List<CommentResponse> findByMemberId(Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow(NotFoundException::new);
        return commentRepository.findAllByMember(member)
                .stream()
                .map(this::mapToCommentResponse)
                .toList();
    }

    public CommentResponse findById(Long id) {
        Comment comment = commentRepository.findById(id).orElseThrow(NotFoundException::new);
        return mapToCommentResponse(comment);
    }

    public CommentResponse update(Long id, CommentRequest commentRequest) {
        Comment comment = commentRepository.findById(id).orElseThrow(NotFoundException::new);
        comment.setContent(commentRequest.getContent());
        commentRepository.save(comment);
        return mapToCommentResponse(comment);
    }

    public void delete(Long id) {
        Comment comment = commentRepository.findById(id).orElseThrow(NotFoundException::new);
        commentRepository.delete(comment);
    }

    private CommentResponse mapToCommentResponse(Comment comment) {
        return CommentResponse.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .created(comment.getCreated())
                .updated(comment.getUpdated())
                .articleId(comment.getArticle().getId())
                .memberId(comment.getMember().getId())
                .name(comment.getMember().getName()).build();
    }
}
