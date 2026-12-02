package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.Causes;

public interface CauseRepo extends JpaRepository<Causes, Long> {

}
