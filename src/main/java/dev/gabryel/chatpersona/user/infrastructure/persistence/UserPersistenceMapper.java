package dev.gabryel.chatpersona.user.infrastructure.persistence;

import dev.gabryel.chatpersona.user.domain.User;

public class UserPersistenceMapper {
    public static User toUserDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getPasswordHash(),
                entity.getRole(),
                entity.getUserImgPath()
        );
    }

    public static UserEntity toUserEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPasswordHash(),
                user.getRole(),
                user.getUserImgPath()
        );
    }
}
