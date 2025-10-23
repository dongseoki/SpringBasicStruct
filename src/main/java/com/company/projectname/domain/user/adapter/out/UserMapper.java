package com.company.projectname.domain.user.adapter.out;

import com.company.projectname.domain.user.domain.User;
import com.company.projectname.domain.user.domain.UserStatus;
import com.company.projectname.infrastructure.persistence.UserJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(target = "status", source = "status", qualifiedByName = "statusToString")
    UserJpaEntity toEntity(User user);
    
    @Mapping(target = "status", source = "status", qualifiedByName = "stringToStatus")
    User toDomain(UserJpaEntity entity);
    
    @Named("statusToString")
    default String statusToString(UserStatus status) {
        return status != null ? status.name() : null;
    }
    
    @Named("stringToStatus")
    default UserStatus stringToStatus(String status) {
        return status != null ? UserStatus.valueOf(status) : null;
    }
}
