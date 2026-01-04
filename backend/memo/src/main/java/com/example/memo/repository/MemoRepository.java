package com.example.memo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.memo.entity.Memo;

public interface MemoRepository extends JpaRepository<Memo,Long> {
    
    @Query("SELECT m FROM Memo m WHERE m.id = :id AND m.deletedFlg = false")
    Optional<Memo> findByIdAndNotDeleted(@Param("id") Long id);
    
    @Query("SELECT m FROM Memo m WHERE m.deletedFlg = false ORDER BY m.createdAt DESC")
    List<Memo> findAllNotDeleted();
}
