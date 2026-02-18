package spring.dto.Integration;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CnpjCityDto {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("nome")
    private String name;

    @JsonProperty("ibge_id")
    private Integer ibgeId;

    @JsonProperty("siafi_id")
    private String siafiId;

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

    public Integer getIbgeId() {
        return ibgeId;
    }

    public void setIbgeId(Integer ibgeId) {
        this.ibgeId = ibgeId;
    }

    public String getSiafiId() {
        return siafiId;
    }

    public void setSiafiId(String siafiId) {
        this.siafiId = siafiId;
    }


    
}
