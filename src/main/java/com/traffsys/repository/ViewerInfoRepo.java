package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.ViewerInfo;

public interface ViewerInfoRepo extends JpaRepository<ViewerInfo, Long> {

}
