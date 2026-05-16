package cl.rentacar.seguros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SegurosApplication {
	public static void main(String[] args) {
		SpringApplication.run(SegurosApplication.class, args);
	}

}
