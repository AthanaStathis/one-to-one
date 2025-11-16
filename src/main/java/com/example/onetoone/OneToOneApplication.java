package com.example.onetoone;

import com.example.onetoone.entities.Address;
import com.example.onetoone.entities.User;
import com.example.onetoone.repositories.AddressRepository;
import com.example.onetoone.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OneToOneApplication {

	public static void main(String[] args) {
		SpringApplication.run(OneToOneApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(UserRepository userRepository,
										AddressRepository addressRepository) {

		return args -> {
			Address address1 = new Address("Nobelgatan", "Malmö");
			Address address2 = new Address("Vårvädersgatan", "Gothenburg");

			User user1 = new User("Athanasios", address1);
			User user2 = new User("Maria");

			addressRepository.save(address1);
			addressRepository.save(address2);

			userRepository.save(user1);
			userRepository.save(user2);

			userRepository.deleteById(1);
			System.out.println(addressRepository.findAll());
		};
	}



}
