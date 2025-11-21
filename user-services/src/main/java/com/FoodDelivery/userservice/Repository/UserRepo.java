package com.FoodDelivery.userservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.FoodDelivery.userservice.Dao.EndUsers;

@Repository
public interface UserRepo extends JpaRepository<EndUsers, Long> {
	@Query("SELECT u FROM EndUsers u WHERE u.userEmail =:email")
	public EndUsers findbyUser_email(@Param(value = "email") String email);
}
