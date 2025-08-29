package com.cjc.app;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.cjc.app.Repository.EmployeeRepository;
import com.cjc.app.model.Employee;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		EmployeeRepository repository = context.getBean(EmployeeRepository.class);

		List<Integer> ids = Arrays.asList(1, 2, 5);
		List<Employee> list = (List<Employee>) repository.findAllById(ids);

		for (Employee emp : list)
		{

			System.out.println("\n*************\n");
			System.out.println(emp);
		}

	

	Optional<Employee>optional = repository.findById(4);if(optional.isPresent())
	{
		Employee employee = optional.get();
		System.out.println(employee);
	}

	long count = repository.count();System.out.println("Total Records Available in Database:"+count);

	int id = 5;
	boolean flag = repository.existsById(id);System.out.println("Record is Present in database:"+flag);

	Employee emp2 = new Employee(222, "Shreya", "Analyst", 5);
	Employee emp3 = new Employee(333, "Sakshi", "Developer", 2);
	Employee emp4 = new Employee(444, "Vaishnavi", "Analyst", 3);
	Employee emp5 = new Employee(444, "Jeevika", "Analyst", 2);

	List<Employee> a1 = Arrays.asList(emp2, emp3, emp4, emp5);repository.saveAll(a1);
	}

	private static void deleteByiddemo(EmployeeRepository repository) {
		int id=4;
		repository.deleteById(id);
	}

	private static void saveSingleRecord(EmployeeRepository repository) {
			
		Employee emp1 = new Employee();
		emp1.setName("Shrutika");
		emp1.setId(111);
		emp1.setDesignation("Developer");
		emp1.setYearsofExp(3);

		repository.save(emp1);

	}

}
