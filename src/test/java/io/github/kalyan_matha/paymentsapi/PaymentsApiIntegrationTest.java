package io.github.kalyan_matha.paymentsapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest 
@AutoConfigureMockMvc 
public class PaymentsApiIntegrationTest {
    
    @Autowired 
    MockMvc mockMvc;            // field injection is fine for tests

    @Test
    void createThenGetPayment() throws Exception {
        // java text block
        String json = """
            {
                "payerName": "Test User",
                "amount": 125.50,
                "currency": "USD"
            }
        """;

        // Create
        String location = mockMvc.perform(post("/api/payments")
                        .contentType(MediaType.APPLICATION_JSON).content(json))
                        .andExpect(status().isCreated())
                        .andExpect(jsonPath("$.status").value("PENDING"))
                        .andReturn().getResponse().getHeader("Location");
        
        // Fetch it back
        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.payerName").value("Test User"))
                .andExpect(jsonPath("$.amount").value(125.50))
                .andExpect(jsonPath("$.currency").value("USD"))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }
}
