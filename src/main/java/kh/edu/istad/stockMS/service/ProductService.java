package kh.edu.istad.stockMS.service;

import kh.edu.istad.stockMS.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> getAllProducts();
    List<ProductResponse> checkAvailability(boolean status, Integer quantity);

}
