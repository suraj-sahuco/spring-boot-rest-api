//package com.rima.userapis.services;
//
//import com.rima.userapis.dto.UserRequestDTO;
//import com.rima.userapis.dto.UserResponseDTO;
//import com.rima.userapis.entity.User;
//import com.rima.userapis.exception.DuplicateUserException;
//import com.rima.userapis.exception.ResourceNotFoundException;
//import com.rima.userapis.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class UserServiceImpl implements UserService {
//
//    @Autowired
//    private UserRepository repo;
//
//    // 🔄 Entity → DTO
//    private UserResponseDTO mapToDTO(User user) {
//        UserResponseDTO dto = new UserResponseDTO();
//        dto.setRollNo(user.getRollNo());
//        dto.setName(user.getName());
//        dto.setPercentage(user.getPercentage());
//        return dto;
//    }
//
//    // 🔄 DTO → Entity
//    private User mapToEntity(UserRequestDTO dto) {
//        User user = new User();
//        user.setName(dto.getName());
//        user.setPercentage(dto.getPercentage());
//        return user;
//    }
//
//    // ✅ CREATE
//    @Override
//    public UserResponseDTO createStudent(UserRequestDTO dto) {
//
//        if (repo.findByName(dto.getName()).isPresent()) {
//            throw new DuplicateUserException("User already exists with this name");
//        }
//
//        User user = mapToEntity(dto);
//        User saved = repo.save(user);
//
//        return mapToDTO(saved);
//    }
//
//    // ✅ GET ALL
//    @Override
//    public List<UserResponseDTO> getAllStudent() {
//        return repo.findAll()
//                .stream()
//                .map(this::mapToDTO)
//                .collect(Collectors.toList());
//    }
//
//    // ✅ GET BY ID
//    @Override
//    public UserResponseDTO getStudentById(int id) {
//        User user = repo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Student not found with id: " + id));
//
//        return mapToDTO(user);
//    }
//
//    // ✅ PUT (FULL REPLACE)
//    @Override
//    public UserResponseDTO updateStudent(int id, UserRequestDTO dto) {
//
//        // existence check
//        repo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Cannot update. Student not found with id " + id));
//
//        // full replace
//        User user = mapToEntity(dto);
//        user.setRollNo(id);
//
//        User updated = repo.save(user);
//
//        return mapToDTO(updated);
//    }
//
//    // ✅ PATCH (PARTIAL UPDATE)
//    @Override
//    public UserResponseDTO patchStudent(int id, UserRequestDTO dto) {
//
//        User student = repo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Cannot patch. Student not found with id " + id));
//
//        if (dto.getName() != null) {
//            student.setName(dto.getName());
//        }
//
//        if (dto.getPercentage() != null) {
//            student.setPercentage(dto.getPercentage());
//        }
//
//        User updated = repo.save(student);
//
//        return mapToDTO(updated);
//    }
//
//    // ✅ DELETE
//    @Override
//    public void deleteStudent(int id) {
//
//        if (!repo.existsById(id)) {
//            throw new ResourceNotFoundException(
//                    "Cannot delete. Student not found with id " + id);
//        }
//
//        repo.deleteById(id);
//    }
//}
//package com.rima.userapis.services;
//
//import com.rima.userapis.dto.UserRequestDTO;
//import com.rima.userapis.dto.UserResponseDTO;
//import com.rima.userapis.entity.User;
//import com.rima.userapis.exception.DuplicateUserException;
//import com.rima.userapis.exception.ResourceNotFoundException;
//import com.rima.userapis.repository.UserRepository;
//import org.modelmapper.ModelMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class UserServiceImpl implements UserService {
//
//    @Autowired
//    private UserRepository repo;
//
//    @Autowired
//    private ModelMapper modelMapper;
//
//    // ✅ CREATE
//    @Override
//    public UserResponseDTO createStudent(UserRequestDTO dto) {
//
//        if (repo.findByName(dto.getName()).isPresent()) {
//            throw new DuplicateUserException("User already exists with this name");
//        }
//
//        // DTO → Entity
//        User user = modelMapper.map(dto, User.class);
//
//        User saved = repo.save(user);
//
//        // Entity → DTO
//        return modelMapper.map(saved, UserResponseDTO.class);
//    }
//
//    // ✅ GET ALL
//    @Override
//    public List<UserResponseDTO> getAllStudent() {
//
//        return repo.findAll()
//                .stream()
//                .map(user -> modelMapper.map(user, UserResponseDTO.class))
//                .toList();
//    }
//
//    // ✅ GET BY ID
//    @Override
//    public UserResponseDTO getStudentById(int id) {
//
//        User user = repo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Student not found with id: " + id));
//
//        return modelMapper.map(user, UserResponseDTO.class);
//    }
//
//    // ✅ PUT (FULL REPLACE)
//    @Override
//    public UserResponseDTO updateStudent(int id, UserRequestDTO dto) {
//
//        // existence check
//        repo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Cannot update. Student not found with id " + id));
//
//        // DTO → Entity
//        User user = modelMapper.map(dto, User.class);
//        user.setRollNo(id); // 🔥 important for update
//
//        User updated = repo.save(user);
//
//        return modelMapper.map(updated, UserResponseDTO.class);
//    }
//
//    // ✅ PATCH (PARTIAL UPDATE)
//    @Override
//    public UserResponseDTO patchStudent(int id, UserRequestDTO dto) {
//
//        User student = repo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Cannot patch. Student not found with id " + id));
//
//        // 🔥 Only update non-null fields
//        if (dto.getName() != null) {
//            student.setName(dto.getName());
//        }
//
//        if (dto.getPercentage() != null) {
//            student.setPercentage(dto.getPercentage());
//        }
//
//        User updated = repo.save(student);
//
//        return modelMapper.map(updated, UserResponseDTO.class);
//    }
//
//    // ✅ DELETE
//    @Override
//    public void deleteStudent(int id) {
//
//        if (!repo.existsById(id)) {
//            throw new ResourceNotFoundException(
//                    "Cannot delete. Student not found with id " + id);
//        }
//
//        repo.deleteById(id);
//    }
//}
//package com.rima.userapis.services;
//
//import com.rima.userapis.dto.UserRequestDTO;
//import com.rima.userapis.dto.UserResponseDTO;
//import com.rima.userapis.entity.User;
//import com.rima.userapis.exception.DuplicateUserException;
//import com.rima.userapis.exception.ResourceNotFoundException;
//import com.rima.userapis.repository.UserRepository;
//import org.modelmapper.ModelMapper;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserServiceImpl implements UserService {
//
//    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
//
//    @Autowired
//    private UserRepository repo;
//
//    @Autowired
//    private ModelMapper modelMapper;
//
//    // ✅ CREATE
//    @Override
//    public UserResponseDTO createStudent(UserRequestDTO dto) {
//
//        log.info("Creating user with name {}", dto.getName());
//
//        if (repo.findByName(dto.getName()).isPresent()) {
//            log.error("Duplicate user found with name {}", dto.getName());
//            throw new DuplicateUserException("User already exists with this name");
//        }
//
//        User user = modelMapper.map(dto, User.class);
//
//        User saved = repo.save(user);
//
//        log.info("User created successfully with id {}", saved.getRollNo());
//
//        return modelMapper.map(saved, UserResponseDTO.class);
//    }
//
//
//    // ✅ GET ALL
//    @Override
//    public Page<UserResponseDTO> getAllStudent(int page, int size) {
//
//        log.info("Fetching users with pagination: page={}, size={}", page, size);
//
//        Pageable pageable = PageRequest.of(page, size);
//
//        Page<User> userPage = repo.findAll(pageable);
//
//        return userPage.map(user -> modelMapper.map(user, UserResponseDTO.class));
//    }
//
//
//    // ✅ GET BY ID
//    @Override
//    public UserResponseDTO getStudentById(int id) {
//
//        log.info("Fetching user with id {}", id);
//
//        User user = repo.findById(id)
//                .orElseThrow(() -> {
//                    log.error("User not found with id {}", id);
//                    return new ResourceNotFoundException(
//                            "Student not found with id: " + id);
//                });
//
//        return modelMapper.map(user, UserResponseDTO.class);
//    }
//
//
//    // ✅ PUT (FULL REPLACE)
//    @Override
//    public UserResponseDTO updateStudent(int id, UserRequestDTO dto) {
//
//        log.info("Updating user with id {}", id);
//
//        repo.findById(id)
//                .orElseThrow(() -> {
//                    log.error("Cannot update. User not found with id {}", id);
//                    return new ResourceNotFoundException(
//                            "Cannot update. Student not found with id " + id);
//                });
//
//        User user = modelMapper.map(dto, User.class);
//        user.setRollNo(id);
//
//        User updated = repo.save(user);
//
//        log.info("User updated successfully with id {}", id);
//
//        return modelMapper.map(updated, UserResponseDTO.class);
//    }
//
//    // ✅ PATCH (PARTIAL UPDATE)
//    @Override
//    public UserResponseDTO patchStudent(int id, UserRequestDTO dto) {
//
//        log.info("Patching user with id {}", id);
//
//        User student = repo.findById(id)
//                .orElseThrow(() -> {
//                    log.error("Cannot patch. User not found with id {}", id);
//                    return new ResourceNotFoundException(
//                            "Cannot patch. Student not found with id " + id);
//                });
//
//        if (dto.getName() != null) {
//            student.setName(dto.getName());
//        }
//
//        if (dto.getPercentage() != null) {
//            student.setPercentage(dto.getPercentage());
//        }
//
//        User updated = repo.save(student);
//
//        log.info("User patched successfully with id {}", id);
//
//        return modelMapper.map(updated, UserResponseDTO.class);
//    }
//
//    // ✅ DELETE
//    @Override
//    public String deleteStudent(int id) {
//
//        log.warn("Deleting user with id {}", id);
//
//        if (!repo.existsById(id)) {
//            log.error("Cannot delete. User not found with id {}", id);
//            throw new ResourceNotFoundException(
//                    "Student not found with id " + id);
//        }
//
//        repo.deleteById(id);
//
//        log.info("User deleted successfully with id {}", id);
//
//        return "Student deleted successfully";
//    }
//
//}
package com.rima.userapis.services;

import com.rima.userapis.dto.UserRequestDTO;
import com.rima.userapis.dto.UserResponseDTO;
import com.rima.userapis.entity.User;
import com.rima.userapis.exception.DuplicateUserException;
import com.rima.userapis.exception.ResourceNotFoundException;
import com.rima.userapis.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository repo;

    // ✅ Constructor Injection
    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    // ✅ CREATE (Builder used)
    @Override
    public UserResponseDTO createStudent(UserRequestDTO dto) {

        if (repo.findByName(dto.getName()).isPresent()) {
            throw new DuplicateUserException("User already exists");
        }


        User user = new User.Builder()
                .name(dto.getName())
                .percentage(dto.getPercentage())
                .build();

        User saved = repo.save(user);
        log.info("Creating user with name {}", dto.getName());
        return mapToResponse(saved);
    }

    // ✅ GET ALL
    @Override
    public Page<UserResponseDTO> getAllStudent(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repo.findAll(pageable)
                .map(this::mapToResponse);
    }

    // ✅ GET BY ID
    @Override
    public UserResponseDTO getStudentById(int id) {

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return mapToResponse(user);
    }

    // ✅ UPDATE (NO builder here)
    @Override
    public UserResponseDTO updateStudent(int id, UserRequestDTO dto) {

        User existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        existing.setName(dto.getName());
        existing.setPercentage(dto.getPercentage());

        return mapToResponse(repo.save(existing));
    }

    // ✅ PATCH
    @Override
    public UserResponseDTO patchStudent(int id, UserRequestDTO dto) {

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (dto.getName() != null) {
            user.setName(dto.getName());
        }

        if (dto.getPercentage() != null) {
            user.setPercentage(dto.getPercentage());
        }

        return mapToResponse(repo.save(user));
    }

    // ✅ DELETE
    @Override
    public String deleteStudent(int id) {

        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }

        repo.deleteById(id);
        return "Deleted successfully";
    }

    // ✅ Manual Mapping
    private UserResponseDTO mapToResponse(User user) {

        UserResponseDTO dto = new UserResponseDTO();
        dto.setRollNo(user.getRollNo());
        dto.setName(user.getName());
        dto.setPercentage(user.getPercentage());

        return dto;
    }
}