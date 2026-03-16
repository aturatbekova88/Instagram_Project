package peaksoft.instagram_project.service;

import peaksoft.instagram_project.dto.follower.FollowerUserResponse;
import peaksoft.instagram_project.dto.follower.ProfileSubscribeResponse;

import java.util.List;

public interface FollowerService {

    ProfileSubscribeResponse subscribe(Long targetId);
    List<FollowerUserResponse> search(String query);
    List<FollowerUserResponse> getAllSubscribersByUserId(Long userId);
    List<FollowerUserResponse> getAllSubscriptionsByUserId(Long userId);
}
