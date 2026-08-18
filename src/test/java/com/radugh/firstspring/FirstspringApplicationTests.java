package com.radugh.firstspring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class FirstspringApplicationTests {

	@Test
	void contextLoads() {
	}

}
