package com.example.BillGenerationSystem.Service;

import com.example.BillGenerationSystem.DTO.StockUpdateRequest;
import com.example.BillGenerationSystem.DTO.StockUpdateResponse;
import com.example.BillGenerationSystem.model.Product;
import com.example.BillGenerationSystem.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public void addProducts(List<Product> products) {
        productRepository.saveAll(products);
    }

    public StockUpdateResponse addStock(StockUpdateRequest request) {
        Product product = productRepository.findById(request.getpId()).orElse(null);
        if (product == null)
        {
            return new StockUpdateResponse(HttpStatus.OK, "invalid product id");
        }
        productRepository.addStock(request.getQuantity(), request.getpId());
        return new StockUpdateResponse(HttpStatus.OK, "stock updated for requested product");
    }
}
