package api.payload.user;

public record CreateUserDTO(
        long id,
        String username,
        String firstName,
        String lastName,
        String email,
        String password,
        String phone,
        int userStatus
) {
}
