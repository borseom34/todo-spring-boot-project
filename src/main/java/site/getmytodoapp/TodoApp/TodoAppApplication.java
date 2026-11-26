package site.getmytodoapp.TodoApp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//@Configuration
//@EnableAutoConfiguration
//@ComponentScan

@Slf4j
@SpringBootApplication
public class TodoAppApplication {
	public static void main(String[] args) {
		ApplicationContext context =
				SpringApplication.run(TodoAppApplication.class, args);
		Service service  = context.getBean(Service.class);

		System.out.println(service.toString());

	}
}
