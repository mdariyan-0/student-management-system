package com.ariyan.springtestback.service;

import com.ariyan.springtestback.model.Token;
import com.ariyan.springtestback.model.User;
import com.ariyan.springtestback.model.UserToken;
import com.ariyan.springtestback.repository.TokenRepo;
import com.ariyan.springtestback.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Date;
import java.util.UUID;

@Service
public class AuthService {

    // Create Wrapper response object for better handling (Improve!!)

    TokenRepo tokenRepo;
    UserRepo userRepo;

    @Autowired
    public AuthService(TokenRepo tokenRepo, UserRepo userRepo) {
        this.tokenRepo = tokenRepo;
        this.userRepo = userRepo;
    }

    private String validation(String email, String password){
        if(email.isEmpty() || password.isEmpty()){
            return "empty";
        }
        if(!email.trim().isEmpty()) {
            boolean doesExist = userRepo.existsById(email);
            if (!doesExist) {
                return "not_found";
            }
            User passSearch = userRepo.findById(email).get();
            if (!passSearch.getPassword().equals(password)) {
                return "password_does_not_match";
            }
        }
        return null;
    }

    public ResponseEntity<?> responseValidation (Token token){
        if(token.getToken().equalsIgnoreCase("not_found")){
            System.out.println("User Not Registered");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Registered");
        } else if (token.getToken().equalsIgnoreCase("password_does_not_match")) {
            System.out.println("Invalid Credentials");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid Credentials");
        } else if (token.getToken().equalsIgnoreCase("empty")) {
            System.out.println("Empty Credentials");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User Details Cannot Be Empty");
        } else if(token.getToken().equalsIgnoreCase("session_expired")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User Session Expired");
        } else if(token.getToken().equalsIgnoreCase("session_invalid")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User Session Invalid");
        }
        return null;
    }

    public User register( User user){
        User res = new User();
        if(user.getPassword().length() < 5){
            res.setName("password");
            return res;
        }
        if(user.getName().trim().isEmpty() || user.getEmail().trim().isEmpty() || user.getPassword().trim().isEmpty()) {
            res.setName("empty");
            return res;
        }
        return userRepo.save(user);
    }

    public Token login(UserToken user) {
        Token res = new Token();
        String basic_validation = validation(user.getEmail(), user.getPassword());
        if(!(basic_validation == null)){
            res.setToken(basic_validation);
            return res;
        }
        res.setToken("session_expired");
        if (!tokenRepo.existsById(user.getTokenID())) {
            return res;
        }

        Token token_ok = tokenRepo.findById(user.getTokenID()).get();
        return token_ok;
    }

    public Token produceToken(User user){
        Token res = new Token();
        String basic_validation = validation(user.getEmail(), user.getPassword());
        if(!(basic_validation == null)){
            res.setToken(basic_validation);
            return res;
        }

        String token_ID = UUID.randomUUID().toString();
        Date date = new Date();
        res.setToken(token_ID);
        res.setCreated(date.getTime());
        res.setExpired(date.getTime() + (30 * 60 *1000));
        res.setEmail(user.getEmail());
        tokenRepo.save(res);

        return res;
    }

    public boolean removeToken(String token){
        if(tokenRepo.existsById(token)){
            tokenRepo.deleteById(token);
            return true;
        }
        return false;
    }

    public boolean autoLogin(String token){
        return tokenRepo.existsById(token);
    }
}
