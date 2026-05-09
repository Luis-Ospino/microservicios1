package com.example.cuentasmovimientos.repository;

import com.example.cuentasmovimientos.entity.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;

@NoRepositoryBean
public interface BaseRepository<E extends BaseEntity> extends JpaRepository<E, Long> {
    List<E> findByActiveTrue();
    Optional<E> findByIdAndActiveTrue(Long id);
}
