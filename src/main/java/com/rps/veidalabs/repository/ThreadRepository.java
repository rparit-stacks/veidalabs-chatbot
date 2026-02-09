package com.rps.veidalabs.repository;

import com.rps.veidalabs.model.Thread;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ThreadRepository extends JpaRepository<Thread, Long> {

    List<Thread> findByChatIdOrderByIdAsc(Long chatId);
}
