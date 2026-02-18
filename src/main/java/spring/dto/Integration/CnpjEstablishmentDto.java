package spring.dto.Integration;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CnpjEstablishmentDto {

    @JsonProperty("cidade")
    private CnpjCityDto city;

     @JsonProperty("ddd1")
    private String IdentificationOne;

    @JsonProperty("ddd2")
    private String IdentificationTwo;

    @JsonProperty("telefone1")
    private String cellPhoneOne;

    @JsonProperty("telefone2")
    private String cellPhoneTwo;

    @JsonProperty("nome_fantasia")
    private String tradeName;

    @JsonProperty("logradouro")
    private String street;

    @JsonProperty("numero")
    private String number;

    @JsonProperty("bairro")
    private String neighborhood;

    @JsonProperty("cep")
    private String zipCode;

    @JsonProperty("tipo")
    private String BussinessUnitType;

    @JsonProperty("data_inicio_atividade")
    private LocalDate activityStartDate;

    public CnpjCityDto getCity() {
        return city;
    }

    public void setCity(CnpjCityDto city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }

    public String getBussinessUnitType() {
        return BussinessUnitType;
    }

    public void setBussinessUnitType(String bussinessUnitType) {
        BussinessUnitType = bussinessUnitType;
    }

    public LocalDate getActivityStartDate() {
        return activityStartDate;
    }

    public void setActivityStartDate(LocalDate activityStartDate) {
        this.activityStartDate = activityStartDate;
    }

    public String getIdentificationOne() {
        return IdentificationOne;
    }

    public void setIdentificationOne(String identificationOne) {
        IdentificationOne = identificationOne;
    }

    public String getIdentificationTwo() {
        return IdentificationTwo;
    }

    public void setIdentificationTwo(String identificationTwo) {
        IdentificationTwo = identificationTwo;
    }

    public String getCellPhoneOne() {
        return cellPhoneOne;
    }

    public void setCellPhoneOne(String cellPhoneOne) {
        this.cellPhoneOne = cellPhoneOne;
    }

    public String getCellPhoneTwo() {
        return cellPhoneTwo;
    }

    public void setCellPhoneTwo(String cellPhoneTwo) {
        this.cellPhoneTwo = cellPhoneTwo;
    }
    
    
    
}
