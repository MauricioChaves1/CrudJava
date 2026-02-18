package spring.dto.Integration;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CnpjResponseDto {
 
    @JsonProperty("cnpj_raiz")
    private String cnpjRaiz;

    @JsonProperty("razao_social")
    private String companyName;

    @JsonProperty("capital_social")
    private BigDecimal shareCapital;

    @JsonProperty("responsavel_federativo")
    private String federativeResponsible;

    @JsonProperty("atualizado_em")
    private OffsetDateTime updatedIn;

    @JsonProperty("socios")
    private List<CnpjPartnerResponseDto> partner;

    @JsonProperty("estabelecimento")
    private CnpjEstablishmentDto establishment;

    public String getCnpjRaiz() {
        return cnpjRaiz;
    }

    public void setCnpjRaiz(String cnpjRaiz) {
        this.cnpjRaiz = cnpjRaiz;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public BigDecimal getShareCapital() {
        return shareCapital;
    }

    public void setShareCapital(BigDecimal shareCapital) {
        this.shareCapital = shareCapital;
    }

    public String getFederativeResponsible() {
        return federativeResponsible;
    }

    public void setFederativeResponsible(String federativeResponsible) {
        this.federativeResponsible = federativeResponsible;
    }

    public OffsetDateTime getUpdatedIn() {
        return updatedIn;
    }

    public void setUpdatedIn(OffsetDateTime updatedIn) {
        this.updatedIn = updatedIn;
    }

    public List<CnpjPartnerResponseDto> getPartner() {
        return partner;
    }

    public void setPartner(List<CnpjPartnerResponseDto> partner) {
        this.partner = partner;
    }

    public CnpjEstablishmentDto getEstablishment() {
        return establishment;
    }

    public void setEstablishment(CnpjEstablishmentDto establishment) {
        this.establishment = establishment;
    }


    

}
