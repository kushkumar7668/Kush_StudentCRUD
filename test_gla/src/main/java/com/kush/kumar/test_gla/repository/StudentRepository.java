package com.kush.kumar.test_gla.repository;

import com.kush.kumar.test_gla.model.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Student student) {

        String sql =
                "INSERT INTO students(id,name,email,course) VALUES(?,?,?,?)";

        return jdbcTemplate.update(
                sql,
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
    }

    public List<Student> findAll() {

        String sql = "SELECT * FROM students";

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Student.class)
        );
    }

    public Student findById(Integer id) {

        String sql =
                "SELECT * FROM students WHERE id=?";

        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(Student.class),
                id
        );
    }

    public int update(Integer id, Student student) {

        String sql =
                "UPDATE students SET name=?,email=?,course=? WHERE id=?";

        return jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                id
        );
    }

    public int delete(Integer id) {

        String sql =
                "DELETE FROM students WHERE id=?";

        return jdbcTemplate.update(sql,id);
    }
}