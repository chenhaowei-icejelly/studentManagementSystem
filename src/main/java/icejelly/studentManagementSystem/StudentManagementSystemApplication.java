package icejelly.studentManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class StudentManagementSystemApplication {

  @Autowired
  private StudentRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemApplication.class, args);
	}

  private String name = "Chen Haowei";
  private int age = 27;

  @GetMapping("/name")
  public String getName(){
    Student student1 = repository.searchByName("Xu Jiaoyi");
    return student1.getName() + student1.getId();
  }

  @PostMapping("/name")
  public void setName(String name){
    this.name=name;
  }
}
