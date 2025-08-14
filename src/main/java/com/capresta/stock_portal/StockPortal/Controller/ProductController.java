package com.capresta.stock_portal.StockPortal.Controller;
import com.capresta.stock_portal.StockPortal.Repository.ProductRepository;
import com.capresta.stock_portal.StockPortal.model.Product;
import com.capresta.stock_portal.StockPortal.Service.ProductService;
import com.capresta.stock_portal.StockPortal.model.ProductResponseDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Allow frontend calls from anywhere
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private Product product;

    @Autowired
    private ProductResponseDTO dto;
    @Autowired
    private ProductRepository productRepository;


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable Long id) {
        Optional<Product> productOptional = productRepository.findById(id);

        if (productOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product with ID " + id + " not found.");
        }

        productRepository.deleteById(id);
        return ResponseEntity.ok("Product with ID " + id + " deleted successfully.");
    }


    // ✅ Set your upload folder here
    private final Path uploadDir = Paths.get("D:/S-SPICES/StockPortal/assets").toAbsolutePath().normalize();

    @PostConstruct
    public void init() throws IOException {
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
            System.out.println("📂 Created upload directory at: " + uploadDir.toAbsolutePath());
        }
    }

    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(
            @RequestParam("productName") String productName,
            @RequestParam("Grounded_Whole") String Grounded_Whole,
            @RequestParam("Master_Pack") String Master_Pack,
            @RequestParam("PerUnitWeight") String PerUnitWeight,
            @RequestParam("location") String location,
            @RequestParam("MrpPerUnit") double MrpPerUnit,
            @RequestParam(value = "ViewPackageFront", required = false) MultipartFile ViewPackageFront,
            @RequestParam(value = "ViewPackageBack", required = false) MultipartFile ViewPackageBack
    ) throws IOException {

        Product product = new Product();
        product.setProductName(productName);
        product.setGrounded_Whole(Grounded_Whole);
        product.setMaster_Pack(Master_Pack);
        product.setPerUnitWeight(PerUnitWeight);
        product.setLocation(location);
        product.setMrpPerUnit(MrpPerUnit);

        if (ViewPackageFront != null && !ViewPackageFront.isEmpty()) {
            product.setViewPackageFront(saveFile(ViewPackageFront));
        }
        if (ViewPackageBack != null && !ViewPackageBack.isEmpty()) {
            product.setViewPackageBack(saveFile(ViewPackageBack));
        }

        Product savedProduct = productRepository.save(product);
        return ResponseEntity.ok(savedProduct);
    }

    private String saveFile(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path targetPath = uploadDir.resolve(fileName).normalize();
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        return fileName; // only store filename, not full path
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(required = false, defaultValue = "") String productName,
            @RequestParam(required = false, defaultValue = "") String location) {

        List<Product> products = productRepository
                .findByProductNameContainingIgnoreCaseAndLocationContainingIgnoreCase(productName, location);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.ok(products); // 200 OK with list of products
    }


    @GetMapping("/file/{fileName:.+}")
    public ResponseEntity<Resource> getFile(@PathVariable String fileName) {
        try {
            Path filePath = uploadDir.resolve(fileName).normalize();
            if (!Files.exists(filePath)) {
                return ResponseEntity.notFound().build();
            }

            UrlResource resource = new UrlResource(filePath.toUri());
            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }

            String contentType;
            if (fileName.toLowerCase().endsWith(".pdf")) {
                contentType = "application/pdf";
            } else {
                contentType = Files.probeContentType(filePath);
                if (contentType == null) {
                    contentType = "application/octet-stream";
                }
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }


    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestParam(required = false) String productName,
            @RequestParam(required = false) String Grounded_Whole,
            @RequestParam(required = false) String Master_Pack,
            @RequestParam(required = false) String PerUnitWeight,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Double MrpPerUnit,
            @RequestParam(value = "image", required = false) MultipartFile ViewPackageFront,
            @RequestParam(value = "labReport", required = false) MultipartFile ViewPackageBack
    ) throws IOException {

        Optional<Product> optionalProduct = productRepository.findById(id);
        if (!optionalProduct.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Product product = optionalProduct.get();

        if (productName != null) product.setProductName(productName);
        if (Grounded_Whole != null) product.setGrounded_Whole(Grounded_Whole);
        if (Master_Pack != null) product.setMaster_Pack(Master_Pack);
        if (PerUnitWeight != null) product.setPerUnitWeight(PerUnitWeight);
        if (location != null) product.setLocation(location);
        if (MrpPerUnit != null) product.setMrpPerUnit(MrpPerUnit);

        if (ViewPackageFront != null && !ViewPackageFront.isEmpty()) {
            product.setViewPackageFront(saveFile(ViewPackageFront));
        }
        if (ViewPackageBack != null && !ViewPackageBack.isEmpty()) {
            product.setViewPackageBack(saveFile(ViewPackageBack));
        }

        Product updatedProduct = productRepository.save(product);
        return ResponseEntity.ok(updatedProduct);
    }


}
