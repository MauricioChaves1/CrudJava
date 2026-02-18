package spring.services.Client;

import java.util.List;

import spring.dto.Client.ClientRequestDto;
import spring.dto.Client.ClientRequestUpdateDto;
import spring.dto.Client.ClientResponseDto;

public interface ClientService {

    public List<ClientResponseDto> findAll();

    public ClientResponseDto findById(Integer id);

    public ClientResponseDto create(ClientRequestDto clientDto);

    public ClientResponseDto update(Integer id ,ClientRequestUpdateDto clientDto);

    public void delete(Integer id);

}
