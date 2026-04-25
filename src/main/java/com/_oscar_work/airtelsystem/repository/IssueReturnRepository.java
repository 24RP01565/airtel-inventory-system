package com._oscar_work.airtelsystem.repository;

import com._oscar_work.airtelsystem.model.IssueReturn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IssueReturnRepository extends JpaRepository<IssueReturn, Long> {
}
