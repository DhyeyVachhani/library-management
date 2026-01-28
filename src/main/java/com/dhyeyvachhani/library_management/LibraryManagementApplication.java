package com.dhyeyvachhani.library_management;

import com.dhyeyvachhani.library_management.command.CommandProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class LibraryManagementApplication implements CommandLineRunner {

	private final CommandProcessor commandProcessor;

	public LibraryManagementApplication(CommandProcessor commandProcessor) {
		this.commandProcessor = commandProcessor;
	}

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (args.length > 0) {
			commandProcessor.processCommands(args[0]);
		}
	}
}
