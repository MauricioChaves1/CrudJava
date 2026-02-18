package spring.Client;


import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import spring.dto.Integration.CnpjResponseDto;

@Component
public class CnpjApiClient {

    private final RestClient cnpjRestClient;

    public CnpjApiClient(RestClient cnpjRestClient) {

        this.cnpjRestClient = cnpjRestClient;
    }

    public CnpjResponseDto consultaCnpj(String cnpj) {

        return cnpjRestClient.get()
                .uri("/{cnpj}", cnpj)
                .retrieve()
                .body(CnpjResponseDto.class);
    }
}
