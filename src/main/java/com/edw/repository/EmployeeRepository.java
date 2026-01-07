package com.edw.repository;

import com.edw.model.Employee;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <pre>
 *  com.edw.repository.EmployeeRepository
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 07 Jan 2026 11:09
 */
@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {
    List<Employee> findTop10ByFirstnameLikeAndLastnameLikeIgnoreCase(String firstname, String lastname);
}
