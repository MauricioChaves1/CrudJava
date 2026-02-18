package spring.services.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spring.dto.User.UserRequesUpdateDto;
import spring.dto.User.UserRequestDto;
import spring.dto.User.UserResponseDto;
import spring.dto.User.UserResponseUpdateDto;
import spring.exception.BadRequestException;
import spring.model.User;
import spring.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository repository, BCryptPasswordEncoder passwordEncoder) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;

    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDto> findAll() {

        return repository.findByDeletedAtIsNull()
                .stream().map(this::toResponseDto)
                .collect(Collectors.toList());

    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto findById(Integer id) {

        User user = findUser(id);

        return toResponseDto(user);

    }

    @Override
    @Transactional
    public UserResponseDto create(UserRequestDto userDto) {

        validationEmail(userDto.getEmail());

        String encodedPassword = handlePassword(userDto.getPassword());

        User user = buildUser(userDto, encodedPassword);

        User saved = repository.save(user);

        return toResponseDto(saved);

    }

    @Override
    @Transactional
    public UserResponseUpdateDto update(Integer id, UserRequesUpdateDto userDto) {

        User user = findUser(id);

        validationEmailForUpdate(id, user.getEmail());

        User userUpdated = buildUpdateUser(userDto, user);

        User updated = repository.save(userUpdated);

        return toResponseUpdateDto(updated);

    }

    @Override
    @Transactional
    public void delete(Integer id) {

        User user = findUser(id);

        user.setDeletedAt(LocalDateTime.now());

        repository.save(user);

    }

    private User findUser(Integer id) {

        User user = repository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new BadRequestException("Usuario não encontrado"));

        return user;
    }

    private UserResponseDto toResponseDto(User user) {

        UserResponseDto dto = new UserResponseDto();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setCreatedAt(user.getCreatedAt());

        return dto;

    }

    private UserResponseUpdateDto toResponseUpdateDto(User user) {

        UserResponseUpdateDto dto = new UserResponseUpdateDto();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setUpdatedAt(user.getUpdatedAt());

        return dto;

    }

    private User buildUser(UserRequestDto dto, String password) {

        User user = new User();

        user.setName(dto.getName().toLowerCase().trim());
        user.setEmail(dto.getEmail().toLowerCase().trim());
        user.setPassword(password);
        user.setCreatedAt(LocalDateTime.now());

        return user;
    }

    private User buildUpdateUser(UserRequesUpdateDto userDto, User user) {

        user.setEmail(userDto.getEmail().toLowerCase().trim());
        user.setUpdatedAt(LocalDateTime.now());

        if (userDto.getPassword() != null) {

            validationPasswordForUpdate(userDto.getPassword());

            user.setPassword(handlePassword(userDto.getPassword()));
        }

        return user;

    }

    private void validationEmail(String email) {

        if (repository.existsByEmailAndDeletedAtIsNull(email)) {

            throw new BadRequestException("Email já cadastrado");

        }

    }

    private void validationEmailForUpdate(Integer id, String email) {

        if (repository.existsByEmailAndDeletedAtIsNullAndIdNot(email, id)) {

            throw new BadRequestException("Email já cadastrado");
        }
    }

    private void validationPasswordForUpdate(String password) {

        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

        if (password.length() < 8) {

            throw new BadRequestException("A senha deve conter no mínimo 8 caracteres");
        }

        if (!password.matches(regex)) {

            throw new BadRequestException(
                    "A senha deve conter letra maiúscula, minúscula, número e caractere especial");

        }

    }

    private String handlePassword(String password) {

        if (password.isBlank()) {

            throw new BadRequestException("Campo senha está vazia");
        }

        return passwordEncoder.encode(password);

    }

}
