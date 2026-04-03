package com.d2d.repository;

import com.d2d.entity.RecordStatus;
import com.d2d.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.d2d.entity.Record;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecordRepository extends JpaRepository<Record, Integer> {
    @Modifying
    @Query("UPDATE Record SET status = :status WHERE id = :id")
    void update(int id, @Param("status") RecordStatus newStatus);

    List<Record> findAllByUserOrderByIdAsc(User user);

    List<Record> findAllByUserAndStatusOrderByIdAsc(User user, RecordStatus status);

    int countByUserAndStatus(User user, RecordStatus status);

    List<Record> findAllByStatus(RecordStatus status);
    List<Record> findAllByStatusAndTitleContainsOrderByIdDesc(RecordStatus status, String titlePart);
    int countAllByStatus(RecordStatus status);
    Optional<Record> findFirstByTitleContains(String titlePart);
}

