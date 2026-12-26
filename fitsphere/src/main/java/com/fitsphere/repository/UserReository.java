package com.fitsphere.repository;

import com.fitsphere.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserReository extends JpaRepository<User , String> {

}
