package com.company.projectname.domain.user.application;

import com.company.projectname.common.exception.BusinessException;
import com.company.projectname.domain.application.UseCase;
import com.company.projectname.domain.user.domain.User;
import com.company.projectname.domain.user.port.in.CreateUserUseCase;
import com.company.projectname.domain.user.port.in.CreateUserCommand;
import com.company.projectname.domain.user.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService implements UseCase, CreateUserUseCase {
    
    private final UserRepositoryPort userRepositoryPort;
    
    @Override
    public User createUser(CreateUserCommand command) {
        // 이메일 중복 체크
        if (userRepositoryPort.existsByEmail(command.getEmail())) {
            throw new BusinessException("USER_EMAIL_DUPLICATE", "이미 존재하는 이메일입니다.");
        }
        
        // 도메인 객체 생성
        User user = User.create(
                command.getEmail(),
                command.getName(),
                command.getPhoneNumber()
        );
        
        // 저장
        return userRepositoryPort.save(user);
    }
    
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepositoryPort.findById(id)
                .orElseThrow(() -> new BusinessException("USER_NOT_FOUND", "사용자를 찾을 수 없습니다."));
    }
    
    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return userRepositoryPort.findByEmail(email)
                .orElseThrow(() -> new BusinessException("USER_NOT_FOUND", "사용자를 찾을 수 없습니다."));
    }
}
