package com.learndocker.crudstudentappwithdocker.repo;

import com.learndocker.crudstudentappwithdocker.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long>{
}
