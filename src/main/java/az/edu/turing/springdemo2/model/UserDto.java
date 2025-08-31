package az.edu.turing.springdemo2.model;

import az.edu.turing.springdemo2.model.enums.UserStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    public UserDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    private String surname;
    @NotNull
    private UserStatus status;
    private String fullName;
    private String createdAt;
    private AddressDto address;

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof UserDto userDto)) {
            return false;
        }

        return Objects.equals(getId(), userDto.getId()) &&
                Objects.equals(getName(), userDto.getName()) &&
                Objects.equals(getSurname(), userDto.getSurname()) && getStatus() == userDto.getStatus();
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getId());
        result = 31 * result + Objects.hashCode(getName());
        result = 31 * result + Objects.hashCode(getSurname());
        result = 31 * result + Objects.hashCode(getStatus());
        return result;
    }
}
