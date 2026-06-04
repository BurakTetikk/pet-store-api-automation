package api.payload.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DDTestUser {
    long id;
    String username;
    String firstName;
    String lastName;
    String email;
    String password;
    String phone;
}
