package peaksoft.instagram_project.service;

import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.post.PostRequest;
import peaksoft.instagram_project.dto.post.PostResponse;

import java.util.List;

public interface PostService {

    PostResponse createPost(PostRequest request);
    PostResponse getPostById(Long postId);
    List<PostResponse> getAllPosts();
    PostResponse updatePost(Long postId, PostRequest request);
    List<PostResponse> instFeed();
    SimpleResponse deletePost(Long postId);
}
