package spring.dto.Integration;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CnpjPartnerResponseDto {

    @JsonProperty("cpf_cnpj_socio")
    private String document;

    @JsonProperty("nome")
    private String name;

    @JsonProperty("tipo")
    private String type;

    @JsonProperty("data_entrada")
    private LocalDate entryDate;

    @JsonProperty("cpf_representante_legal")
    private String representative;

    @JsonProperty("nome_representante")
    private String nameRepresentative;

    @JsonProperty("faixa_etaria")
    private String ageGroup;

    @JsonProperty("atualizado_em")
    private OffsetDateTime UpdatedIn;

    @JsonProperty("pais_id")
    private String countryId;

    @JsonProperty("qualificacao_representante")
    private String representativeQualification;

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public String getRepresentative() {
        return representative;
    }

    public void setRepresentative(String representative) {
        this.representative = representative;
    }

    public String getNameRepresentative() {
        return nameRepresentative;
    }

    public void setNameRepresentative(String nameRepresentative) {
        this.nameRepresentative = nameRepresentative;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    public OffsetDateTime getUpdatedIn() {
        return UpdatedIn;
    }

    public void setUpdatedIn(OffsetDateTime updatedIn) {
        UpdatedIn = updatedIn;
    }

    public String getCountryId() {
        return countryId;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public String getRepresentativeQualification() {
        return representativeQualification;
    }

    public void setRepresentativeQualification(String representativeQualification) {
        this.representativeQualification = representativeQualification;
    }

    
}
