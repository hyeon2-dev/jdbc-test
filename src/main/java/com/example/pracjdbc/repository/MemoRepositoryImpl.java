package com.example.pracjdbc.repository;

import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

public class MemoRepositoryImpl implements MemoRepository{

    private final JdbcTemplate jdbcTemplate;

    public MemoRepositoryImpl(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate((dataSource));
    }
}
