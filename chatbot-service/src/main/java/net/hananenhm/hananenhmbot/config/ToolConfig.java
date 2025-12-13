package net.hananenhm.hananenhmbot.config;

import net.hananenhm.hananenhmbot.tools.MicroservicesTools;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.function.FunctionCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ToolConfig {

    @Autowired
    private MicroservicesTools microservicesTools;

    @Bean
    @Primary
    @ConditionalOnMissingBean(name = "customToolCallbackProvider")
    public ToolCallbackProvider customToolCallbackProvider() {
        return new ToolCallbackProvider() {
            @Override
            public ToolCallback[] getToolCallbacks() {
                List<ToolCallback> callbacks = new ArrayList<>();

                // Ajouter les tools microservices
                callbacks.add(FunctionCallback.builder()
                        .function("getAllCustomers", microservicesTools.getAllCustomers())
                        .description("Get all customers from the customer service")
                        .build());

                callbacks.add(FunctionCallback.builder()
                        .function("getCustomerById", microservicesTools.getCustomerById())
                        .description("Get a specific customer by ID")
                        .inputType(MicroservicesTools.CustomerIdRequest.class)
                        .build());

                callbacks.add(FunctionCallback.builder()
                        .function("getAllProducts", microservicesTools.getAllProducts())
                        .description("Get all products from the inventory service")
                        .build());

                callbacks.add(FunctionCallback.builder()
                        .function("getProductById", microservicesTools.getProductById())
                        .description("Get a specific product by ID")
                        .inputType(MicroservicesTools.ProductIdRequest.class)
                        .build());

                callbacks.add(FunctionCallback.builder()
                        .function("getAllBills", microservicesTools.getAllBills())
                        .description("Get all bills from the billing service")
                        .build());

                callbacks.add(FunctionCallback.builder()
                        .function("getBillById", microservicesTools.getBillById())
                        .description("Get a specific bill by ID")
                        .inputType(MicroservicesTools.BillIdRequest.class)
                        .build());

                return callbacks.toArray(new ToolCallback[0]);
            }
        };
    }
}