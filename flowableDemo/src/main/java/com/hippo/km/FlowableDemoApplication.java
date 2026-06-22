package com.hippo.km;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.hippo.km.service.MyService;

@SpringBootApplication(proxyBeanMethods = false)
public class FlowableDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlowableDemoApplication.class, args);
	}

}
