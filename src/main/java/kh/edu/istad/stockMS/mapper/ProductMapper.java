package kh.edu.istad.stockMS.mapper;

import kh.edu.istad.stockMS.dto.ProductResponse;
import kh.edu.istad.stockMS.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse toProductResponse(Product product);

}
