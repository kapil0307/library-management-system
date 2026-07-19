package net.REST.LMS.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="books")
public class Book {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long bookId;

    @Column(nullable=false)
    private String title;

    @Column(nullable=false)
    private String author;
    private String category;
    private Integer totalCopies;
    private Integer availableCopies;
}
