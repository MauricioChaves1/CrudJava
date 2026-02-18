package spring.services.User;

import java.util.List;

import spring.dto.User.UserRequesUpdateDto;
import spring.dto.User.UserRequestDto;
import spring.dto.User.UserResponseDto;
import spring.dto.User.UserResponseUpdateDto;

public interface UserService {
    
    public List<UserResponseDto> findAll();

    public UserResponseDto findById(Integer id);

    public UserResponseDto create(UserRequestDto user);

    public UserResponseUpdateDto update(Integer id,UserRequesUpdateDto user);

    public void delete(Integer id);

}
