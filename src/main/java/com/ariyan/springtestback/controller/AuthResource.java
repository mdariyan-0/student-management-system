package com.ariyan.springtestback.controller;

import com.ariyan.springtestback.model.OnlyToken;
import com.ariyan.springtestback.model.Token;
import com.ariyan.springtestback.model.User;
import com.ariyan.springtestback.model.UserToken;
import com.ariyan.springtestback.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 *EndPoints:

 * 1. 8080/auth/api/register -- Post -- adds user to DB and creates the user account
 * 2. 8080/auth/api/login -- Post -- if userToken is present in client side , logs the user in
 * 3. 8080/auth/api/produceToken -- Post -- Generates session_token
 * 4. 8080/auth/api/logout -- Post -- Logs out the user and clears the session_token
 * 5. 8080/auth/api/autoLogin -- Post -- Auto logins the user if user token is still active
 */

@RestController
@RequestMapping("auth/api")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthResource {

    AuthService authService;

    @Autowired
    public AuthResource(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> userRegister(@RequestBody User user){
        User res = authService.register(user);
        if(res.getName().equalsIgnoreCase("password")){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Password Size Less Than 5");
        } else if (res.getName().equalsIgnoreCase("empty")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User Details Cannot Be Empty");
        }
        
        return ResponseEntity.ok(res);
    }

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody UserToken user){
        Token token = authService.login(user);
        ResponseEntity<?> response = authService.responseValidation(token);
        if(!(response == null)){
            return response;
        }
        return ResponseEntity.ok(token);
    }

    @PostMapping("/produceToken")
    public ResponseEntity<?> produceToken(@RequestBody User user){
        Token token = authService.produceToken(user);
        ResponseEntity<?> response = authService.responseValidation(token);
        if(!(response == null)){
            return response;
        }
        return ResponseEntity.ok(token);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> removeToken(@RequestBody OnlyToken token){
        boolean res = authService.removeToken(token.getToken());
        if(!res){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Token Not Found, can't log out");
        }
        return ResponseEntity.ok("Successfully logged out");
    }

    @PostMapping("/autoLogin")
    public ResponseEntity<?> autoLogin(@RequestBody OnlyToken token){
        boolean res = authService.autoLogin(token.getToken());
        if(!res){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Session Expired, Login again");
        }

        return ResponseEntity.ok("Session still active Auto logged in");
    }
}
