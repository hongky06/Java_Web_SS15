package org.example.java_web_ss15_bai1.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.example.java_web_ss15_bai1.dto.ProductCreateDTO;
import org.example.java_web_ss15_bai1.entity.Product;
import org.example.java_web_ss15_bai1.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private Cloudinary cloudinary;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public boolean addProduct(ProductCreateDTO productCreateDTO) {
        String urlImage = "";

        // Kiểm tra xem người dùng có upload ảnh không
        if (productCreateDTO.getImage() != null && !productCreateDTO.getImage().isEmpty()) {
            try {
                // Upload lên Cloudinary
                Map uploadResult = cloudinary.uploader().upload(
                        productCreateDTO.getImage().getBytes(),
                        ObjectUtils.asMap("resource_type", "auto")
                );
                // Lấy link ảnh công khai
                urlImage = (String) uploadResult.get("url");
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }

        Product product = new Product();
        product.setName(productCreateDTO.getName());
        product.setDescription(productCreateDTO.getDescription());
        product.setPrice(productCreateDTO.getPrice());
        product.setQuantity(productCreateDTO.getQuantity());
        product.setImageUrl(urlImage);

        productRepository.save(product);
        return true;
    }
}