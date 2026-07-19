package net.REST.LMS.repository;

import net.REST.LMS.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book,Long> {


}
