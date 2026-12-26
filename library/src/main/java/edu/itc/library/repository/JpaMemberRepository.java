package edu.itc.library.repository;

import edu.itc.library.domain.Member;
import edu.itc.library.domain.MemberRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaMemberRepository extends JpaRepository<Member, String>, MemberRepository {}
