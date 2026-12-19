package br.com.taskflow.entity.Usuario;

public record UserViewDTO(
        Long id,
        String nickname,
        String email
) {
    public UserViewDTO(User user){
        this(user.getId(), user.getNickname(), user.getEmail());
    }
}
