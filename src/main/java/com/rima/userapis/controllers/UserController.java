package com.rima.userapis.controllers;

import com.rima.userapis.dto.UserRequestDTO;
import com.rima.userapis.dto.UserResponseDTO;
import com.rima.userapis.services.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> getAllStudent(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return ResponseEntity.ok(userService.getAllStudent(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getStudent(@PathVariable int id) {
        return ResponseEntity.ok(userService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createStudent(
            @Valid @RequestBody UserRequestDTO dto) {

        UserResponseDTO created = userService.createStudent(dto);

        return ResponseEntity
                .created(URI.create("/api/users/" + created.getRollNo()))
                .body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateStudents(
            @PathVariable int id,
            @Valid @RequestBody UserRequestDTO dto) {

        return ResponseEntity.ok(userService.updateStudent(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDTO> patchStudent(
            @PathVariable int id,
            @RequestBody UserRequestDTO dto) {

        return ResponseEntity.ok(userService.patchStudent(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeStudent(@PathVariable int id) {
        userService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}