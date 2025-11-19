package com.animesh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.animesh.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

}
