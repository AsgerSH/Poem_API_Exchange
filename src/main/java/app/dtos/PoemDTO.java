package app.dtos;

import app.entities.Poem;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class PoemDTO {

    private Integer id;
    private String title;
    private String text;
    private String author;

    public PoemDTO(Poem poem) {
        this.id = poem.getId();
        this.title = poem.getTitle();
        this.text = poem.getText();
        this.author = poem.getAuthor();
    }

    public PoemDTO(Integer id, String title, String text, String author) {
        this.id = id;
        this.author = author;
        this.title = title;
        this.text = text;
    }

    public static List<PoemDTO> toDTOList(List<Poem> resultList) {
        return resultList.stream().map(PoemDTO::new).toList();
    }
}
