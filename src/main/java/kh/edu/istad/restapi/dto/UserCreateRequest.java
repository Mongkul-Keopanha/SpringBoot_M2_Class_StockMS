package kh.edu.istad.restapi.dto;

public record UserCreateRequest(
        String role,
        String name,
        String username,
        String password,
        String email
) {
}
