package skill4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {

        Student s = new Student(101, "Reethu", "CS", 2);

        // Setter Injection
        s.setCourse("AI");
        s.setYear(3);

        return s;
    }
}