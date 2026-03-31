package hage.jonathan.cardbuilder.services;

import hage.jonathan.cardbuilder.dto.UserDto;
import hage.jonathan.cardbuilder.mapper.UserMapper;
import hage.jonathan.cardbuilder.model.User;
import hage.jonathan.cardbuilder.respositories.LoginRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final LoginRepository loginRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public LoginService(LoginRepository loginRepository, UserMapper userMapper) {
        this.loginRepository = loginRepository;
        this.userMapper = userMapper;
    }

    public UserDto getUser(String login, String password) {
        User user = loginRepository.findByUsername(login);

        if (user == null || !encoder.matches(password, user.getHashPassword())) {
            throw new RuntimeException("Identifiants incorrects.");
        }

        return userMapper.toUserDto(user);
    }
}