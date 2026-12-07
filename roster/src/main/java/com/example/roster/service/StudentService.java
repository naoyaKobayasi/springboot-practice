package com.example.roster.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.roster.entity.Student;
import com.example.roster.exception.StudentNotFoundException;

@Service 
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private long nextId = 1;

    public StudentService() {
		create(new Student("2401001", "山田 太郎", "ヤマダ タロウ", 1, "情報工学科", "yamada@example.com"));
		create(new Student("2401002", "佐藤 花子", "サトウ ハナコ", 1, "情報工学科", "sato@example.com"));
		create(new Student("2302015", "鈴木 一郎", "スズキ イチロウ", 2, "電子工学科", "suzuki@example.com"));
	}
    
    // 全件
    public List<Student> findAll() {
        return students;
    }

    // 新規登録
    public Student create(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    // １件取得
    public Student findById(Long id) {
        return students.stream()
            .filter(s -> s.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new StudentNotFoundException(id));
    }
}
