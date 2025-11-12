package rw.ac.auca.ihuze;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("rw.ac.auca.ihuze")
public class IhuzeApplication {
    public static void main(String[] args) {
        SpringApplication.run(IhuzeApplication.class, args);
    }
}