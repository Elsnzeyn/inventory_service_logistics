package org.example.inventoryservicelogistics.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.inventoryservicelogistics.model.Comment;
import org.example.inventoryservicelogistics.repository.CommentRepository;
import org.example.inventoryservicelogistics.service.CommentService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;

    @Override
    public String addComment(Comment comment){
        commentRepository.save(comment);
        return String.format("%s message is given by %s", comment.getMessage(), comment.getClientId());
    }
}
