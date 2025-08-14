package com.capresta.stock_portal.StockPortal.Controller;

import com.capresta.stock_portal.StockPortal.mailSender.MailService;
import com.capresta.stock_portal.StockPortal.mailSender.PreorderRequest;
import com.capresta.stock_portal.StockPortal.mailSender.ProductsDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*")
public class MailController {

    @Autowired
    private MailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendPreorderEmail(@RequestBody PreorderRequest preorderRequest) {
        try {
            String mobile = preorderRequest.getMobile();
            List<ProductsDetails> products = preorderRequest.getProducts();

            StringBuilder messageBuilder = new StringBuilder();
            messageBuilder.append("📱 Mobile Number: ").append(mobile).append("\n\n");
            messageBuilder.append("🛒 Ordered Products:\n");

            for (ProductsDetails product : products) {
                messageBuilder.append("Product Name : ").append(product.getProductName()).append("\n");
                messageBuilder.append("Grounded_Whole :").append(product.getGrounded_Whole()).append("\n");
                messageBuilder.append(" Master_Pack : ").append(product.getMaster_Pack()).append("\n");
                messageBuilder.append(" PerUnitWeight : ").append(product.getPerUnitWeight()).append(" \n");
                messageBuilder.append("  Location : ").append(product.getLocation()).append("\n");
                messageBuilder.append(" MrpPerUnit : ").append(product.getMrpPerUnit()).append("\n");


            }

            // Subject will now include the mobile number
            String subject = "Pre-Order from Mobile: " + mobile;

            emailService.sendEmail(
                    "shringispices@gmail.com",
                    subject,
                    messageBuilder.toString()
            );

            return ResponseEntity.ok("✅ Preorder email sent successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Failed to send preorder email: " + e.getMessage());
        }
    }
}
