package com.example.demo.model;

import java.io.Serializable;

public record UserDto(Long id,String name) implements Serializable {

}
