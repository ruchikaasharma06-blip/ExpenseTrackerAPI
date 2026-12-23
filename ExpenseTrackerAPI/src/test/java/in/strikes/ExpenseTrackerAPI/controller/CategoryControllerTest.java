package in.strikes.ExpenseTrackerAPI.controller;

import in.strikes.ExpenseTrackerAPI.exception.ResourceNotFoundException;
import in.strikes.ExpenseTrackerAPI.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CategoryController.class)
public class CategoryControllerTest {

    @MockitoBean
    CategoryService categoryService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void notExistingCategoryShouldReturn404() throws Exception {
        when(categoryService.getCategory(83L)).thenThrow(new ResourceNotFoundException("CATEGORY NOT FOUND"));

        mockMvc.perform(get("/api/category/83"))
                .andExpect(status().isNotFound()).andExpect(jsonPath("$.message")
                        .value("CATEGORY NOT FOUND"));

    }

}
