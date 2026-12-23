package in.strikes.ExpenseTrackerAPI.controller;
import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetResponseDTO;
import in.strikes.ExpenseTrackerAPI.exception.ResourceNotFoundException;
import in.strikes.ExpenseTrackerAPI.service.BudgetService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BudgetController.class)
public class BudgetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean BudgetService budgetService;

    @Test
    void validPostShouldReturn201Status() throws Exception {
        BudgetRequestDTO dto = new BudgetRequestDTO(1L,1L,new BigDecimal("90000"));

        BudgetResponseDTO responseDTO = new BudgetResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setMonthlyLimit(new BigDecimal("90000"));

        when(budgetService.createBudget(any(BudgetRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/budget").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))).andExpect(status().isCreated())
                .andExpect(jsonPath("$.monthlyLimit").value("90000"));

    }

    @Test
    void negativeLimitShouldReturnStatus400() throws Exception {
        BudgetRequestDTO dto = new BudgetRequestDTO(1L,1L,new BigDecimal("-4000"));

        mockMvc.perform(post("/api/budget").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.monthlyLimit")
                        .value("Monthly limit must be greater than 0"));
    }

    @Test
    void notExistingIdsShouldReturn404status() throws Exception {

        when(budgetService.getBudget(83L)).thenThrow(new ResourceNotFoundException("BUDGET NOT FOUND"));

        mockMvc.perform(get("/api/budget/83"))
                .andExpect(status().isNotFound()).andExpect(jsonPath("$.message")
                        .value("BUDGET NOT FOUND"));

    }

    @Test
    void missingUserIdShouldReturn400() throws Exception{
        BudgetRequestDTO dto = new BudgetRequestDTO();
        dto.setCategoryId(1L);
        dto.setMonthlyLimit(new BigDecimal("900"));

        mockMvc.perform(post("/api/budget").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.userId")
                        .value("User Id is required"));
    }


}
