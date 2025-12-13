package net.hananenhm.hananenhmbot.tools;

import net.hananenhm.hananenhmbot.feign.BillingClient;
import net.hananenhm.hananenhmbot.feign.CustomerClient;
import net.hananenhm.hananenhmbot.feign.ProductClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class MicroservicesTools {

    @Autowired
    private CustomerClient customerClient;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private BillingClient billingClient;

    @Description("Get all customers from the customer service")
    public Function<Void, String> getAllCustomers() {
        return (input) -> {
            try {
                return customerClient.getAllCustomers();
            } catch (Exception e) {
                return "Error retrieving customers: " + e.getMessage();
            }
        };
    }

    @Description("Get a specific customer by ID")
    public Function<CustomerIdRequest, String> getCustomerById() {
        return (request) -> {
            try {
                return customerClient.getCustomerById(request.customerId());
            } catch (Exception e) {
                return "Error retrieving customer: " + e.getMessage();
            }
        };
    }

    @Description("Get all products from the inventory service")
    public Function<Void, String> getAllProducts() {
        return (input) -> {
            try {
                return productClient.getAllProducts();
            } catch (Exception e) {
                return "Error retrieving products: " + e.getMessage();
            }
        };
    }

    @Description("Get a specific product by ID")
    public Function<ProductIdRequest, String> getProductById() {
        return (request) -> {
            try {
                return productClient.getProductById(request.productId());
            } catch (Exception e) {
                return "Error retrieving product: " + e.getMessage();
            }
        };
    }

    @Description("Get all bills from the billing service")
    public Function<Void, String> getAllBills() {
        return (input) -> {
            try {
                return billingClient.getAllBills();
            } catch (Exception e) {
                return "Error retrieving bills: " + e.getMessage();
            }
        };
    }

    @Description("Get a specific bill by ID")
    public Function<BillIdRequest, String> getBillById() {
        return (request) -> {
            try {
                return billingClient.getBillById(request.billId());
            } catch (Exception e) {
                return "Error retrieving bill: " + e.getMessage();
            }
        };
    }

    // Request records
    public record CustomerIdRequest(Long customerId) {}
    public record ProductIdRequest(String productId) {}
    public record BillIdRequest(Long billId) {}
}
