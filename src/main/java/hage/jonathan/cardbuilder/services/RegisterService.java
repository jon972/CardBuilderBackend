package hage.jonathan.cardbuilder.services;

import hage.jonathan.cardbuilder.dto.UserDto;
import hage.jonathan.cardbuilder.mapper.UserMapper;
import hage.jonathan.cardbuilder.model.User;
import hage.jonathan.cardbuilder.respositories.LoginRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegisterService {

    private final LoginRepository loginRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public RegisterService(LoginRepository loginRepository, UserMapper userMapper) {
        this.loginRepository = loginRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserDto register(String login, String password) {
        if (loginRepository.existsByUsername(login)) {
            throw new IllegalArgumentException("Ce nom d'utilisateur est déjà pris.");
        }

        User user = new User();
        user.setUsername(login);
        user.setHashPassword(encoder.encode(password));

        return userMapper.toUserDto(loginRepository.save(user));
    }
}