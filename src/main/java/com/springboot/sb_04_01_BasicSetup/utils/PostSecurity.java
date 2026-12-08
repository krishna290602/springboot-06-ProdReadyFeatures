package com.springboot.sb_04_01_BasicSetup.utils;

import com.springboot.sb_04_01_BasicSetup.dto.PostDTO;
import com.springboot.sb_04_01_BasicSetup.entities.PostEntity;
import com.springboot.sb_04_01_BasicSetup.entities.UserEntity;
import com.springboot.sb_04_01_BasicSetup.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSecurity {

    private final PostService postService;

    boolean isOwnerOfPost(Long postId){
        UserEntity user = (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        PostDTO post = postService.getPostById(postId);
        return post.getUserDto().getId().equals(user.getId());
    }

}
