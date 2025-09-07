package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.RouteEntity;

public interface RouteRepo extends CrudRepository<RouteEntity, Long>{
	
	@Query(value="select * from route  where user_id=:bookingID",nativeQuery = true)
	public Optional<RouteEntity> getRouteByBookingID(@Param("bookingID") Long bookingID);

}
