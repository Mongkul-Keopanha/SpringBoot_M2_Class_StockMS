package kh.edu.istad.stockMS.service.Impl;

import kh.edu.istad.stockMS.dto.ProductResponse;
import kh.edu.istad.stockMS.mapper.ProductMapper;
import kh.edu.istad.stockMS.repository.ProductRepository;
import kh.edu.istad.stockMS.service.ProductService;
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
