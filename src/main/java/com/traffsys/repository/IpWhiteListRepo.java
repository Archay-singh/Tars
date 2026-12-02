package com.traffsys.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.traffsys.entity.IpWhitelist;

public interface IpWhiteListRepo extends JpaRepository<IpWhitelist, String> {

	@Query(value = "SELECT ipw.ip FROM IpWhitelist ipw")
	List<String> findByIp();

}
