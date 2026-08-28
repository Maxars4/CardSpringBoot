package org.maxars.controllers;

import org.maxars.dto.ResponseResult;
import org.maxars.model.User;
import org.maxars.security.jwt.JwtTokenProvider;
import org.maxars.security.UserDetailsImpl;
import org.maxars.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService;

    private AuthenticationManager authenticationManager;

    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    public UserController(UserService userService, AuthenticationManager authenticationManager, JwtTokenProvider jwtTokenProvider) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping("/auth")
    public ResponseEntity<ResponseResult<String>> login(@RequestParam String login, @RequestParam String password) {
        Authentication authentication = this.authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login, password));
        long id = ((UserDetailsImpl) authentication.getPrincipal()).getId();
        User user = this.jwtTokenProvider.encode(id);
        String token = this.jwtTokenProvider.createToken(user);

        return new ResponseEntity<>(new ResponseResult<>(null, token), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ResponseResult<User>> add(@Valid @RequestBody User user) {
        this.userService.add(user);

        return new ResponseEntity<>(new ResponseResult<>(null, user), HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ResponseResult<User>> get(@PathVariable long id) {
        User res = this.userService.get(id);

        return new ResponseEntity<>(new ResponseResult<>(null, res), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<ResponseResult<User>> get(Authentication authentication) {
        long id = ((UserDetailsImpl) authentication.getPrincipal()).getId();
        User res = this.userService.get(id);

        return new ResponseEntity<>(new ResponseResult<>(null, res), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseResult<List<User>>> get() {
        List<User> res = this.userService.get();

        return new ResponseEntity<>(new ResponseResult<>(null, res), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<ResponseResult<User>> delete(@PathVariable long id) {
        User res = this.userService.delete(id);

        return new ResponseEntity<>(new ResponseResult<>(null, res), HttpStatus.OK);
    }
}
