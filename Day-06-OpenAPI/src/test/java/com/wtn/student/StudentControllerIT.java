package com.wtn.student;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerIT {
    @Autowired MockMvc mvc;

    @Test
    void createsThenLists() throws Exception {
        String body = """
            {"studentName":"Ravi","email":"ravi@example.com","marks":72}
            """;
        mvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON).content(body))
           .andExpect(status().isCreated());
        mvc.perform(get("/students"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$[0].studentName").value("Ravi"));
    }

    @Test
    void rejectsBadInput() throws Exception {
        mvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
                .content("{\"studentName\":\"\",\"email\":\"x\",\"marks\":150}"))
           .andExpect(status().isBadRequest());
    }

    @Test
    void returns404ForMissingStudent() throws Exception {
        mvc.perform(get("/students/999")).andExpect(status().isNotFound());
    }
}
