package spring.dto.Client;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

public class ClientResponseDto {

    private Integer id;

    private String name;

    private String tradeName;

    private String document;

    private String email;

    private BigDecimal shareCapital;

    private String businessUnitType;

    private OffsetDateTime updateIn;

    private LocalDate activityStartDate;

    private ClientAddressResponseDto address;

    private List<ClientContactResponseDto> contacts;

    private List<ClientPartnerResponseDto> partners;

    private LocalDateTime createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getShareCapital() {
        return shareCapital;
    }

    public void setShareCapital(BigDecimal shareCapital) {
        this.shareCapital = shareCapital;
    }

    public String getBusinessUnitType() {
        return businessUnitType;
    }

    public void setBusinessUnitType(String businessUnitType) {
        this.businessUnitType = businessUnitType;
    }

    public LocalDate getActivityStartDate() {
        return activityStartDate;
    }

    public void setActivityStartDate(LocalDate activityStartDate) {
        this.activityStartDate = activityStartDate;
    }

    public ClientAddressResponseDto getAddress() {
        return address;
    }

    public void setAddress(ClientAddressResponseDto address) {
        this.address = address;
    }

    public List<ClientContactResponseDto> getContacts() {
        return contacts;
    }

    public void setContacts(List<ClientContactResponseDto> contacts) {
        this.contacts = contacts;
    }

    public List<ClientPartnerResponseDto> getPartners() {
        return partners;
    }

    public void setPartners(List<ClientPartnerResponseDto> partners) {
        this.partners = partners;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdateIn() {
        return updateIn;
    }

    public void setUpdateIn(OffsetDateTime updateIn) {
        this.updateIn = updateIn;
    }

}
