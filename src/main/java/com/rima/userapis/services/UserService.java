package com.rima.userapis.services;

import com.rima.userapis.dto.UserRequestDTO;
import com.rima.userapis.dto.UserResponseDTO;
import com.rima.userapis.entity.User;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {

    UserResponseDTO createStudent(UserRequestDTO dto);

    // ✅ GET ALL
    Page<UserResponseDTO> getAllStudent(int page, int size);

    UserResponseDTO getStudentById(int id);
    UserResponseDTO updateStudent(int id, UserRequestDTO dto);

    UserResponseDTO patchStudent(int id, UserRequestDTO dto);

    String deleteStudent(int id);
}