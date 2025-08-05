package com.backstage.template1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@SpringBootApplication
public class ServiceInfoApplication {
	public static void main(String[] args) {
		SpringApplication.run(ServiceInfoApplication.class, args);
	}
	
	@GetMapping("/day")
	String printDate(){
		return LocalDate.now().toString();
	}
	
	@PostMapping("/")
	public Map<String, Object> processRequest(@RequestBody Map<String, Object> request) {
		// Обработка входящего JSON
		String bki = (String) request.get("bki");
		String clientId = (String) request.get("client_id");
		String test = (String) request.get("test");
		String modifier = (String) request.get("modifier");
		
		// Логирование для отладки
		System.out.println("Received request - bki: " + bki + ", client_id: " + clientId + 
						  ", test: " + test + ", modifier: " + modifier);
		
		// Возвращаем обработанные данные
		return Map.of(
			"status", "success",
			"received_data", request,
			"processed_at", LocalDate.now().toString(),
			"message", "Request processed successfully"
		);
	}
}
