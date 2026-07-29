package com.redditclone.reddit_backend.repository;

import com.redditclone.reddit_backend.entity.Comment;
import com.redditclone.reddit_backend.entity.Post;
import com.redditclone.reddit_backend.entity.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
  List<Comment> findByPost(Post post);

  List<Comment> findByParent(Comment parent);

  List<Comment> findByAuthor(User currentUser);
}
