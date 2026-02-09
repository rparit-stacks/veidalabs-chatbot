package com.rps.veidalabs.repository;

import com.rps.veidalabs.model.Resources;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResourcesRepository extends JpaRepository<Resources, Long> {

    List<Resources> findByThreadIdOrderByIdAsc(Long threadId);
}
