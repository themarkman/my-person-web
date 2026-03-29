package com.docsite.backend.service;

import com.docsite.backend.entity.Comment;
import com.docsite.backend.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    public List<Comment> getCommentsByDocumentId(Long documentId) {
        return commentRepository.findByDocumentIdOrderByCreateTimeDesc(documentId);
    }

    public Comment addComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}
