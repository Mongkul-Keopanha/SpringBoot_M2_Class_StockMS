package kh.edu.istad.restapi.service.Impl;

import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.mapper.ProductMapper;
import kh.edu.istad.restapi.repository.ProductRepository;
import kh.edu.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper mapper;

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream().map(mapper::toProductResponse).toList();
    }

    @Override
    public List<ProductResponse> checkAvailability(boolean status, Integer qty) {
        return productRepository.findAvailableProducts(status,qty).stream().map(mapper::toProductResponse).toList();
    }
}
