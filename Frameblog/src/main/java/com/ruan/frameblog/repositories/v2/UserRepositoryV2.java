package com.ruan.frameblog.repositories.v2;

import com.ruan.frameblog.models.v2.UserV2;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositoryV2 extends JpaRepository <UserV2, Long> {

    UserV2 findByUsername (String login);
}
