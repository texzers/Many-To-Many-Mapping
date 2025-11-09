package com.employee.one_to_many.Repository;

import com.employee.one_to_many.Entity.Companies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompaniesRepo extends JpaRepository<Companies, Long> {
}
