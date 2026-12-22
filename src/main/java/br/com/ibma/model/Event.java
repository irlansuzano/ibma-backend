package br.com.ibma.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "O título é obrigatório")
    private String title;

    @Column(nullable = false)
    @NotBlank(message = "A descrição é obrigatória")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String longDescription;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime date;

    private String image;

    private String location;

    private boolean isFavorite;

    private String homeDescription;

    private boolean registrationOpen;

    @ManyToOne
    @JoinColumn(name = "ministry_id")
    private Ministry ministry;
}
