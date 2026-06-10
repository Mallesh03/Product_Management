package com.mallesh.productmanagement.cli;

import com.mallesh.productmanagement.dto.ProductRequestDTO;
import com.mallesh.productmanagement.dto.ProductResponseDTO;
import com.mallesh.productmanagement.exception.ProductNotFoundException;
import com.mallesh.productmanagement.service.ProductService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.console.enabled", havingValue = "true", matchIfMissing = true)
public class ConsoleApplicationRunner implements CommandLineRunner {

    private final ProductService productService;
    private final Validator validator;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleApplicationRunner(ProductService productService, Validator validator) {
        this.productService = productService;
        this.validator = validator;
    }

    @Override
    public void run(String... args) {
        System.out.println("\nProduct Management Console Application");
        System.out.println("======================================");

        while (true) {
            printMenu();
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> createProduct();
                case "2" -> listProducts();
                case "3" -> getProductById();
                case "4" -> updateProduct();
                case "5" -> deleteProduct();
                case "0" -> {
                    System.out.println("Exiting application. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid selection. Enter a number between 0 and 5.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\nChoose an action:");
        System.out.println("1. Create product");
        System.out.println("2. List all products");
        System.out.println("3. Get product by ID");
        System.out.println("4. Update product");
        System.out.println("5. Delete product");
        System.out.println("0. Exit");
        System.out.print("Selection: ");
    }

    private void createProduct() {
        System.out.println("\nCreate a new product");
        ProductRequestDTO dto = readProductInput();
        if (dto == null || !validate(dto)) {
            return;
        }

        ProductResponseDTO response = productService.createProduct(dto);
        System.out.println("Product created successfully: " + formatProduct(response));
    }

    private void listProducts() {
        System.out.println("\nProduct list:");
        List<ProductResponseDTO> products = productService.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        products.forEach(product -> System.out.println(formatProduct(product)));
    }

    private void getProductById() {
        Long id = readLong("Product ID");
        if (id == null) {
            return;
        }

        try {
            ProductResponseDTO product = productService.getProductById(id);
            System.out.println(formatProduct(product));
        } catch (ProductNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void updateProduct() {
        Long id = readLong("Product ID");
        if (id == null) {
            return;
        }

        System.out.println("Enter updated values:");
        ProductRequestDTO dto = readProductInput();
        if (dto == null || !validate(dto)) {
            return;
        }

        try {
            ProductResponseDTO updated = productService.updateProduct(id, dto);
            System.out.println("Product updated successfully: " + formatProduct(updated));
        } catch (ProductNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void deleteProduct() {
        Long id = readLong("Product ID");
        if (id == null) {
            return;
        }

        try {
            productService.deleteProduct(id);
            System.out.println("Product deleted successfully.");
        } catch (ProductNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private ProductRequestDTO readProductInput() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        Double price = readDouble("Price");
        if (price == null) {
            return null;
        }
        Integer quantity = readInteger("Quantity");
        if (quantity == null) {
            return null;
        }
        return ProductRequestDTO.builder()
                .name(name)
                .price(price)
                .quantity(quantity)
                .build();
    }

    private boolean validate(ProductRequestDTO dto) {
        Set<ConstraintViolation<ProductRequestDTO>> violations = validator.validate(dto);
        if (violations.isEmpty()) {
            return true;
        }
        System.out.println("Validation failed:");
        violations.forEach(violation -> System.out.println(" - " + violation.getPropertyPath() + ": " + violation.getMessage()));
        return false;
    }

    private Long readLong(String label) {
        System.out.print(label + ": ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println(label + " is required.");
            return null;
        }
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid number for " + label + ".");
            return null;
        }
    }

    private Double readDouble(String label) {
        System.out.print(label + ": ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println(label + " is required.");
            return null;
        }
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid decimal number for " + label + ".");
            return null;
        }
    }

    private Integer readInteger(String label) {
        System.out.print(label + ": ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println(label + " is required.");
            return null;
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid integer for " + label + ".");
            return null;
        }
    }

    private String formatProduct(ProductResponseDTO product) {
        return String.format("[ID=%d] %s | Price=%.2f | Quantity=%d",
                product.getId(), product.getName(), product.getPrice(), product.getQuantity());
    }
}
