package com.yatramargportal.Nashik;

import com.yatramargportal.Nashik.entity.User;
import com.yatramargportal.Nashik.entity.enums.Role;
import com.yatramargportal.Nashik.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

@SpringBootTest
class NashikApplicationTests {

	@Autowired
	private JwtService jwtService;

	@Test
	void contextLoads() {

		//User user = new User(4L, "anuj@gmail.com", "1234","Anuj");
		User user = User.builder()
				.id(1L)
				.email("pallavichau25@gmail.com")
				.password("1234")
				.name("Pallavi")
				.roles(Set.of(Role.USER))
				.build();

		String token = jwtService.generateAccessToken(user);

		System.out.println(token);

		//Long id = jwtService.getUserIdFromToken("eyJhbGciOiJIUzM4NCJ9" +
		//		".eyJzdWIiOiI0IiwiZW1haWwiOiJhbnVqQGdtYWlsLmNvbSIsInJvbGVzIjpbIlVTRVIiLCJBRE1JTiJdLCJpYXQiOjE3MjE2NTMyNTgsImV4cCI6MTcyMTY1MzMxOH0.fhjAtKv56iN9XsyPxNh6V3rr6Eds9LuWVkqklcRQNzgTq7GY-46TG2LFvyDshiZe");

		Long id = jwtService.getUserIdFromToken(token);
		System.out.println(id);

	}

}
