package com.example.demo.service;

import com.example.demo.dto.product.ProductDTO;
import com.example.demo.dto.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductClient {

    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    public ProductDTO getProduct(Long productId) {

        List<ServiceInstance> instances =
                discoveryClient.getInstances("PRODUCT-SERVICE");

        if (instances.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "PRODUCT-SERVICE hiện không khả dụng"
            );
        }

        try {
            String url = instances.get(0).getUri() + "/api/v1/products/" + productId;

            ApiResponse<ProductDTO> response = restClient.get()
                    .uri(url)
                    .retrieve()
                    .body(new ParameterizedTypeReference<ApiResponse<ProductDTO>>() {});

            return response.getData();

        } catch (ResourceAccessException ex) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "PRODUCT-SERVICE hiện không khả dụng",
                    ex
            );
        }
    }
}
