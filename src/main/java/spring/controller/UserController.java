package spring.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import spring.dto.User.UserRequesUpdateDto;
import spring.dto.User.UserRequestDto;
import spring.dto.User.UserResponseDto;
import spring.dto.User.UserResponseUpdateDto;
import spring.services.User.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    private UserController(UserService service) {

        this.service = service;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponseDto> findAll() {

        return service.findAll();

    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponseDto findById(@PathVariable Integer id) {

        return service.findById(id);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UserResponseDto> create(@Valid @RequestBody UserRequestDto user) {

        UserResponseDto response = service.create(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<UserResponseUpdateDto> update(@Valid @PathVariable Integer id,
            @RequestBody UserRequesUpdateDto user) {

        UserResponseUpdateDto response = service.update(id, user);

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {

        service.delete(id);
    }

}
