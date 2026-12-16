package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse toProductResponse(Product product);

}
