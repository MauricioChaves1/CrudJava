package spring.dto.Client;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClientPartnerResponseDto {

    private Integer id;
    private String partnerName;
    private String partnerDocument;
    private String partnerType;
    private String ageRange;
    private LocalDate entryDate;
    private String legalRepresentativeName;
    private String legalRepresentativeDocument;

    private LocalDateTime createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public String getPartnerDocument() {
        return partnerDocument;
    }

    public void setPartnerDocument(String partnerDocument) {
        this.partnerDocument = partnerDocument;
    }

    public String getPartnerType() {
        return partnerType;
    }

    public void setPartnerType(String partnerType) {
        this.partnerType = partnerType;
    }

    public String getAgeRange() {
        return ageRange;
    }

    public void setAgeRange(String ageRange) {
        this.ageRange = ageRange;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public String getLegalRepresentativeName() {
        return legalRepresentativeName;
    }

    public void setLegalRepresentativeName(String legalRepresentativeName) {
        this.legalRepresentativeName = legalRepresentativeName;
    }

    public String getLegalRepresentativeDocument() {
        return legalRepresentativeDocument;
    }

    public void setLegalRepresentativeDocument(String legalRepresentativeDocument) {
        this.legalRepresentativeDocument = legalRepresentativeDocument;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
