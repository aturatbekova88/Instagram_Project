package peaksoft.instagram_project.api;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import peaksoft.instagram_project.dto.follower.FollowerUserResponse;
import peaksoft.instagram_project.dto.follower.ProfileSubscribeResponse;
import peaksoft.instagram_project.service.FollowerService;

import java.util.List;

@RestController
@RequestMapping("/api/followers")
@RequiredArgsConstructor
public class FollowerApi {

    private final FollowerService followerService;


    @GetMapping("/search")
    public List<FollowerUserResponse> search(@RequestParam String name) {
        return followerService.search(name);
    }

    //подписаться/отписаться
    @PostMapping("/subscribe/{targetId}")
    public ProfileSubscribeResponse subscribe(@PathVariable Long targetId) {
        return followerService.subscribe(targetId);
    }

    @GetMapping("/subscribers/{userId}")
    public List<FollowerUserResponse> getSubscribers(@PathVariable Long userId) {
        return followerService.getAllSubscribersByUserId(userId);
    }

    @GetMapping("/subscriptions/{userId}")
    public List<FollowerUserResponse> getSubscriptions(@PathVariable Long userId) {
        return followerService.getAllSubscriptionsByUserId(userId);
    }
}
