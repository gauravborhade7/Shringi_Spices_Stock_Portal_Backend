package com.capresta.stock_portal.StockPortal.Service;
import com.capresta.stock_portal.StockPortal.Repository.ProductRepository;
import com.capresta.stock_portal.StockPortal.model.Product;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public List<Product> findByProductNameContainingIgnoreCaseAndLocationIgnoreCase(String name,String location) {
        return productRepository.findByProductNameContainingIgnoreCaseAndLocationContainingIgnoreCase(name,location);
    }


//    public Product addProduct(Product product, MultipartFile ViewPackageFront, MultipartFile ViewPackageBack) {
//        try {
//            if (ViewPackageFront != null && !ViewPackageFront.isEmpty()) {
//                product.getViewPackageFront(ViewPackageFront.getBytes());
//            }
//            if (ViewPackageBack != null && !ViewPackageBack.isEmpty()) {
//                product.getViewPackageBack(ViewPackageBack.getBytes());
//            }
//
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to read files", e);
//        }
//
//        return productRepository.save(product);
//    }


//    public Product addProduct(Product product, MultipartFile labReport) {
//        try {
//            if (labReport != null && !labReport.isEmpty()) {
//                product.setLabReport(labReport.getBytes());
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//            throw new RuntimeException("Error reading lab report file", e);
//        }
//
//        return productRepository.save(product);
//    }

    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id).map(product -> {
            product.setProductName(updatedProduct.getProductName());
            product.setGrounded_Whole(updatedProduct.getGrounded_Whole());
            product.setMaster_Pack(updatedProduct.getMaster_Pack());
            product.setPerUnitWeight(updatedProduct.getPerUnitWeight());
            product.setLocation(updatedProduct.getLocation());
            product.setMrpPerUnit(updatedProduct.getMrpPerUnit());
            product.setViewPackageFront(updatedProduct.getViewPackageFront());
            product.setViewPackageBack(updatedProduct.getViewPackageBack());

            return productRepository.save(product);
        }).orElse(null); // Alternatively, throw an exception if not found
    }

    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
