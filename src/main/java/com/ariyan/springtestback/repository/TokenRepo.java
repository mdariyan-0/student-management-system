package com.ariyan.springtestback.repository;

import com.ariyan.springtestback.model.Token;
import org.springframework.data.repository.CrudRepository;

public interface TokenRepo extends CrudRepository<Token, String> {

}
