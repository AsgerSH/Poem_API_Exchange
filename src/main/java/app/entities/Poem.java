package app.entities;

import app.dtos.PoemDTO;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Poem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="title", length=100, nullable = false)
    private String title;

    @Column(name="text", nullable = false)
    private String text;

    @Column(name="author", nullable = false)
    private String author;


    public Poem(PoemDTO dto) {
        this.id = dto.getId();
        this.title = dto.getTitle();
        this.text = dto.getText();
        this.author = dto.getAuthor();
    }

}

