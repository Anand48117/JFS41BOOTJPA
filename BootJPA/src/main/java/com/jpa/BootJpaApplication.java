package com.jpa;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@SpringBootApplication
public class BootJpaApplication {
	private final StudentRepository studentRepository;

	BootJpaApplication(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public static void main(String[] args) {
		ApplicationContext context = null;
		context = SpringApplication.run(BootJpaApplication.class, args);
		StudentRepository repository = context.getBean(StudentRepository.class);
//		Student obj = new Student();
//		obj.setName("MONKEY");
//		obj.setEmail("monkey@gmail.com");
//		obj.setPassword("monkey@123");
//		obj.setCgpa(9.3);
//		
//		repository.save(obj);
		
//		List<Student> stuList = repository.findAll();
//		for(Student stu : stuList) {
//			System.out.println(stu);
//		}
		
//		Student obj = repository.findById(202).orElse(new Student());
//		if(obj.getId() != 0) {
//			System.out.println(obj);
//		}else {
//			System.out.println("Invalid student id..........");
//		}
		
//		Student obj = repository.findById(452).orElse(new Student());
//		if(obj.getId() != 0) {
//			obj.setPassword("MONKEY@223");
//			repository.save(obj);
//			System.out.println("Student updated.............");
//		}else {
//			System.out.println("Invalid student id..........");
//		}
		
		Student obj = repository.findByEmailAndPassword("zoro@gmail.com", "zoro@123").orElse(new Student());
		if(obj.getId() != 0) {
			System.out.println(obj);
			System.out.println("Student Found.........");
		}else {
			System.out.println("Invalid email/password");
		}

	}
}

