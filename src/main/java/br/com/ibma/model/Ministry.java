package br.com.ibma.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "ministries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ministry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "O título do ministério é obrigatório")
    private String title;

    @Column(nullable = false, length = 1000)
    @NotBlank(message = "A descrição é obrigatória")
    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres")
    private String description;

    private String leader;
    private String schedule;
    private String contact;
    private String image;
}
