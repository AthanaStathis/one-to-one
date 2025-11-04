package com.example.onetoone;

import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class OneToOneApplication {

	public static void main(String[] args) {
		SpringApplication.run(OneToOneApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(StudentRepository studentRepository) {
		return args -> {
			List<Student> students = getStudents();
			studentRepository.saveAll(students);

			Optional<Student> studentIdOne = studentRepository.findStudentById(1);
			System.out.println("Student with id 1: " + studentIdOne);

			var res = studentRepository.updateNameById("newFirstName",
					"newLastName",
					1);

			System.out.println("__________ " + res);
			Optional<Student> updatedStudent = studentRepository.findStudentById(1);
			System.out.println(updatedStudent);

			var delRes = studentRepository.deleteStudentById(1);
			System.out.println("#### " + delRes);

			var res3 = studentRepository.findStudentById(1);
			System.out.println("===== " + res3);


		};
	}

	private static List<Student> getStudents() {
		Faker faker = new Faker();
		List<Student> students = new ArrayList<>();

		for (int i = 0; i < 20; i++) {
			String firstName = faker.name().firstName();
			String lastName = faker.name().lastName();
			String email = firstName + "." + lastName + "@email.com";
			int age = faker.number().numberBetween(18, 60);
			Student student = new Student(firstName, lastName, email, age);
			students.add(student);
		}
		return students;
	}

}
