package practice.spring.helloworld.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import practice.spring.helloworld.models.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{
        
}
