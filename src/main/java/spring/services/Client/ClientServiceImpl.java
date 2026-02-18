package spring.services.Client;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.Client.CnpjApiClient;
import spring.dto.Client.ClientAddressResponseDto;
import spring.dto.Client.ClientContactResponseDto;
import spring.dto.Client.ClientPartnerResponseDto;
import spring.dto.Client.ClientRequestDto;
import spring.dto.Client.ClientRequestUpdateDto;
import spring.dto.Client.ClientResponseDto;
import spring.dto.Integration.CnpjResponseDto;
import spring.exception.BadRequestException;
import spring.model.Cities;
import spring.model.Client;
import spring.model.ClientAddress;
import spring.model.ClientContact;
import spring.model.ClientPartner;
import spring.repository.CitiesRepository;
import spring.repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

    private final CnpjApiClient cnpjApiClient;
    private ClientRepository repository;
    private CitiesRepository citiesRepository;
    private BCryptPasswordEncoder passwordEncoder;

    public ClientServiceImpl(ClientRepository repository, CnpjApiClient cnpjApiClient,
            CitiesRepository citiesRepository, BCryptPasswordEncoder passwordEncoder) {

        this.repository = repository;
        this.cnpjApiClient = cnpjApiClient;
        this.citiesRepository = citiesRepository;
        this.passwordEncoder = passwordEncoder;

    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponseDto> findAll() {

        return repository.findByDeletedAtIsNull()
                .stream()
                .map(this::clientToResponseDto)
                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponseDto findById(Integer id) {

        Client client = findActiveClient(id);

        return clientToResponseDto(client);

    }

    @Override
    @Transactional
    public ClientResponseDto create(ClientRequestDto clientDto) {

        String cnpj = normalizeAndValidateCnpj(clientDto.getDocument());

        CnpjResponseDto cnpjData = cnpjApiClient.consultaCnpj(cnpj);

        Client client = buildClient(clientDto, cnpj, cnpjData);
        List<ClientPartner> clientPartners = clientBuildPartners(client, cnpjData);
        ClientAddress clientAddress = clientBuildAddress(client, cnpjData);
        List<ClientContact> clientContacts = clientBuildContacts(client, cnpjData);

        client.setContacts(clientContacts);
        client.setPartners(clientPartners);
        client.setAddress(clientAddress);

        Client saved = repository.save(client);

        return clientToResponseDto(saved);

    }

    @Override
    @Transactional
    public ClientResponseDto update(Integer id, ClientRequestUpdateDto clientDto) {

        emailVerification(id, clientDto);

        Client client = updateClient(id, clientDto);

        Client saved = repository.save(client);

        return clientToResponseDto(saved);

    }

    @Override
    @Transactional
    public void delete(Integer id) {

        Client client = findActiveClient(id);

        client.setDeletedAt(LocalDateTime.now());
        repository.save(client);
    }

    private Client buildClient(ClientRequestDto clientDto, String cnpj, CnpjResponseDto cnpjData) {

        Client client = new Client();
        client.setDocument(cnpj);
        client.setEmail(normalize(clientDto.getEmail().toLowerCase()));
        client.setName(normalize(cnpjData.getCompanyName()));
        client.setPassword(handlePassword(clientDto.getPassword()));
        client.setTradeName(cnpjData.getEstablishment().getTradeName());
        client.setBussinessUnitType(cnpjData.getEstablishment().getBussinessUnitType());
        client.setShareCapital(cnpjData.getShareCapital());
        client.setUpdateIn(cnpjData.getUpdatedIn());
        client.setActivityStartDate(cnpjData.getEstablishment().getActivityStartDate());
        client.setCreatedAt(LocalDateTime.now());

        return client;
    }

    private List<ClientContact> clientBuildContacts(Client client, CnpjResponseDto cnpjData) {

        List<ClientContact> contacts = new ArrayList<>();

        if (cnpjData.getEstablishment() == null) {
            return contacts;
        }

        if (cnpjData.getEstablishment().getCellPhoneOne() != null) {
            ClientContact contactOne = new ClientContact();
            contactOne.setClient(client);
            contactOne.setDdd(cnpjData.getEstablishment().getIdentificationOne());
            contactOne.setContact(cnpjData.getEstablishment().getCellPhoneOne());
            contactOne.setCreatedAt(LocalDateTime.now());
            contacts.add(contactOne);
        }

        if (cnpjData.getEstablishment().getCellPhoneTwo() != null) {
            ClientContact contactTwo = new ClientContact();
            contactTwo.setClient(client);
            contactTwo.setDdd(cnpjData.getEstablishment().getIdentificationTwo());
            contactTwo.setContact(cnpjData.getEstablishment().getCellPhoneTwo());
            contactTwo.setCreatedAt(LocalDateTime.now());
            contacts.add(contactTwo);
        }

        return contacts;
    }

    private List<ClientPartner> clientBuildPartners(Client client, CnpjResponseDto cnpjData) {

        if (cnpjData.getPartner() == null || cnpjData.getPartner().isEmpty()) {

            return List.of();

        }

        return cnpjData.getPartner().stream().map(partnerDto -> {

            ClientPartner clientPartner = new ClientPartner();

            clientPartner.setClient(client);

            clientPartner.setDocument(maskDocument(partnerDto.getDocument()));
            clientPartner.setName(partnerDto.getName());
            clientPartner.setType(partnerDto.getType());
            clientPartner.setEntryDate(partnerDto.getEntryDate());
            clientPartner.setLegalRepresentativeDocument(maskDocument(partnerDto.getRepresentative()));
            clientPartner.setLegalRepresentativeName(partnerDto.getNameRepresentative());
            clientPartner.setAgeRange(partnerDto.getAgeGroup());
            clientPartner.setCreatedAt(LocalDateTime.now());

            return clientPartner;

        }).collect(Collectors.toList());
    }

    private ClientAddress clientBuildAddress(Client client, CnpjResponseDto cnpjData) {

        ClientAddress clientAddress = new ClientAddress();

        clientAddress.setClient(client);

        clientAddress.setStreet(cnpjData.getEstablishment().getStreet());
        clientAddress.setNumber(cnpjData.getEstablishment().getNumber());
        clientAddress.setNeighborhood(cnpjData.getEstablishment().getNeighborhood());
        clientAddress.setZipCode(cnpjData.getEstablishment().getZipCode());
        clientAddress.setCreatedAt(LocalDateTime.now());

        clientAddress.setCity(findCityForIbgeId(cnpjData.getEstablishment().getCity().getIbgeId()));

        return clientAddress;
    }

    private Cities findCityForIbgeId(Integer ibgeId) {

        Cities city = citiesRepository.findByIbgeCode(ibgeId)
                .orElseThrow(() -> new BadRequestException("Cidade não encontrada")

                );

        return city;

    }

    private String maskDocument(String document) {
        if (document == null) {
            return "*******";
        }
        return "*".repeat(document.length());
    }

    private Client findActiveClient(Integer id) {

        Client client = repository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new BadRequestException("Cliente não encontrado"));

        return client;
    }

    private ClientResponseDto clientToResponseDto(Client client) {

        ClientResponseDto clientDto = new ClientResponseDto();
        clientDto.setId(client.getId());
        clientDto.setName(client.getName());
        clientDto.setTradeName(client.getTradeName());
        clientDto.setDocument(client.getDocument());
        clientDto.setEmail(client.getEmail());
        clientDto.setShareCapital(client.getShareCapital());
        clientDto.setBusinessUnitType(client.getBussinessUnitType());
        clientDto.setActivityStartDate(client.getActivityStartDate());
        clientDto.setCreatedAt(client.getCreatedAt());
        clientDto.setAddress(toAddressResponseDto(client.getAddress()));
        clientDto.setContacts(toContactResponseDtoList(client.getContacts()));
        clientDto.setPartners(toPartnerResponseDtoList(client.getPartners()));

        return clientDto;
    }

    private ClientAddressResponseDto toAddressResponseDto(ClientAddress address) {
        if (address == null)
            return null;

        ClientAddressResponseDto dto = new ClientAddressResponseDto();
        dto.setId(address.getId());
        dto.setStreet(address.getStreet());
        dto.setNumber(address.getNumber());
        dto.setNeighborhood(address.getNeighborhood());
        dto.setZipCode(address.getZipCode());
        dto.setCreatedAt(address.getCreatedAt());

        dto.setCityId(address.getCity().getId());
        dto.setCityName(address.getCity().getName());
        dto.setRegion(address.getCity().getState().getRegion());

        return dto;
    }

    private List<ClientPartnerResponseDto> toPartnerResponseDtoList(List<ClientPartner> partners) {
        if (partners == null)
            return List.of();

        return partners.stream().map(partner -> {
            ClientPartnerResponseDto dto = new ClientPartnerResponseDto();
            dto.setId(partner.getId());
            dto.setPartnerName(partner.getName());
            dto.setPartnerDocument(partner.getDocument());
            dto.setPartnerType(partner.getType());
            dto.setAgeRange(partner.getAgeRange());
            dto.setEntryDate(partner.getEntryDate());
            dto.setLegalRepresentativeName(partner.getLegalRepresentativeName());
            dto.setLegalRepresentativeDocument(partner.getLegalRepresentativeDocument());
            dto.setCreatedAt(partner.getCreatedAt());
            return dto;

        }).toList();
    }

    private List<ClientContactResponseDto> toContactResponseDtoList(List<ClientContact> contacts) {
        if (contacts == null)
            return List.of();

        return contacts.stream().map(contact -> {
            ClientContactResponseDto dto = new ClientContactResponseDto();
            dto.setId(contact.getId());
            dto.setDdd(contact.getDdd());
            dto.setContact(contact.getContact());
            dto.setCreatedAt(contact.getCreatedAt());
            return dto;
        }).toList();
    }

    private String normalizeAndValidateCnpj(String document) {

        String cnpj = document.replaceAll("\\D", "");

        if (cnpj.length() != 14) {
            throw new BadRequestException("CNPJ deve conter 14 dígitos");
        }

        validateCnpjUnique(cnpj);

        return cnpj;
    }

    private void validateCnpjUnique(String document) {

        if (repository.existsByDocument(document)) {
            throw new BadRequestException("CNPJ já cadastrado");
        }
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }

    private String handlePassword(String password) {

        if (password.isBlank()) {

            throw new BadRequestException("Campo senha está vazia");
        }

        return passwordEncoder.encode(password);

    }

    private Client updateClient(Integer id, ClientRequestUpdateDto dto) {

        Client client = findActiveClient(id);
        client.setEmail(normalize(dto.getEmail().toLowerCase()));
        client.setUpdatedAt(LocalDateTime.now());

        return client;
    }

    private void emailVerification(Integer id, ClientRequestUpdateDto dto) {

        if (repository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new BadRequestException("Email já está em uso");
        }
    }
}
