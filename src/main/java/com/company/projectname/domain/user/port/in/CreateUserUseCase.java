package com.company.projectname.domain.user.port.in;

import com.company.projectname.domain.user.domain.User;

public interface CreateUserUseCase {
    User createUser(CreateUserCommand command);
}
