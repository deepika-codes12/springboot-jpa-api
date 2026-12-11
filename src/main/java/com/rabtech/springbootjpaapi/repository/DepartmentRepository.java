
package com.rabtech.springbootjpaapi.repository;

import com.rabtech.springbootjpaapi.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
