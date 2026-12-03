package com.knf.dev.demo.crudapplication;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.knf.dev.demo.crudapplication.model.User;

class CrudApplicationTests {

	@Test
	void userPropertiesCanBeReadAndUpdatedWithoutStartingTheApplication() {
		User user = new User("Ada", "Lovelace", "ada@example.com");
		user.setId("ada@example.com@123");

		assertEquals("ada@example.com@123", user.getId());
		assertEquals("Ada", user.getFirstName());
		assertEquals("Lovelace", user.getLastName());
		assertEquals("ada@example.com", user.getEmailId());

		user.setFirstName("Augusta");
		assertEquals("Augusta", user.getFirstName());
	}
}
