package com.redditclone.reddit_backend.repository;

import com.redditclone.reddit_backend.entity.Subreddit;
import com.redditclone.reddit_backend.entity.SubredditMember;
import com.redditclone.reddit_backend.entity.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubredditMemberRepository extends JpaRepository<SubredditMember, Long> {

  SubredditMember findByUserAndSubredditAndLeavedAtIsNull(User user, Subreddit subreddit);

  List<SubredditMember> findBySubredditAndLeavedAtIsNull(Subreddit subreddit);
}
