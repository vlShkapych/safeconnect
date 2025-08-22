package com.vshk.safeconnect;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

import com.vshk.safeconnect.domain.RequestContext;
import com.vshk.safeconnect.entity.RoleEntity;
import com.vshk.safeconnect.enumeration.Authority;
import com.vshk.safeconnect.repository.RoleRepository;
import com.vshk.safeconnect.service.UserService;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}


}
