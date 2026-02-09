package com.example.pracjdbc.repository;

import com.example.pracjdbc.entity.Memo;

import java.util.List;
import java.util.Optional;

public interface MemoRepository {

    Memo save(Memo memo);
    Optional<Memo> findById(Long id);
    List<Memo> findAll();
    Memo updateContent(Memo memo);
    void deleteById(Long id);
}
