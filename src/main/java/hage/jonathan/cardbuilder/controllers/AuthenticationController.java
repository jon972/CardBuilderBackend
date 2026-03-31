package hage.jonathan.cardbuilder.controllers;

import hage.jonathan.cardbuilder.dto.LoginDto;
import hage.jonathan.cardbuilder.dto.UserDto;
import hage.jonathan.cardbuilder.services.JwtService;
import hage.jonathan.cardbuilder.services.LoginService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<UserDto> login(@RequestBody LoginDto loginDto, HttpServletResponse response) {
        UserDto userDto = loginService.getUser(loginDto.login(), loginDto.password());

        String jwt = jwtService.generateToken(loginDto.login());

        ResponseCookie cookie = ResponseCookie.from("access_token", jwt)
            .httpOnly(true)
            .secure(false)     // false en dev HTTP, true en prod HTTPS
            .path("/")
            .sameSite("Lax")   // ou Strict / None selon ton besoin
            .maxAge(15 * 60)   // 15 min
            .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return new ResponseEntity<>(userDto, HttpStatus.OK);

    }
}
