package hage.jonathan.cardbuilder.controllers;

import hage.jonathan.cardbuilder.dto.LoginDto;
import hage.jonathan.cardbuilder.dto.UserDto;
import hage.jonathan.cardbuilder.services.RegisterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegisterController {

    private final RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginDto loginDto) {
        try {
            UserDto userDto = registerService.register(loginDto.login(), loginDto.password());
            return new ResponseEntity<>(userDto, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }
}