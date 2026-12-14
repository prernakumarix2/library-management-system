package com.newton.library.repository;
import com.newton.library.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MemberRepository extends JpaRepository<Member,Long> { boolean existsByEmail(String email); }
