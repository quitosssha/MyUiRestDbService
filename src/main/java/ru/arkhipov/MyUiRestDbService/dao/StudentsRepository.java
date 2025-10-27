package ru.arkhipov.MyUiRestDbService.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.arkhipov.MyUiRestDbService.entity.Student;

@Repository
public interface StudentsRepository extends JpaRepository<Student, Integer> {
}
