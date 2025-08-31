package az.edu.turing.springdemo2.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreationReq {

    @NotBlank
    private String firstName;
    @NotBlank
    private String surname;
}
