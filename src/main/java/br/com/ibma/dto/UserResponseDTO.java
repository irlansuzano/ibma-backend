package br.com.ibma.dto;

import br.com.ibma.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {
    private Long id;
    private String email;
    private String name;
    private User.Role role;
    private String cpf;
    private String phone;
    private String address;
    private String birthDate;
    private boolean isBaptized;
    private String sector;
    private Long ministryId;

    public static UserResponseDTO fromEntity(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .role(user.getRole())
                .cpf(user.getCpf())
                .phone(user.getPhone())
                .address(user.getAddress())
                .birthDate(user.getBirthDate())
                .isBaptized(user.isBaptized())
                .sector(user.getSector())
                .ministryId(user.getMinistry() != null ? user.getMinistry().getId() : null)
                .build();
    }
}
