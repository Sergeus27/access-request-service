package ru.yandex.education.backendai.accessrequests;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

// Endpoint-тест переезда поля dateOfVisit -> visitDate.
// Проверяет четыре вещи из задания:
//   1) вход принимает старое имя dateOfVisit;
//   2) вход принимает новое имя visitDate;
//   3) ответ всегда возвращает visitDate с отправленной датой;
//   4) старого имени dateOfVisit в ответе нет.
@SpringBootTest
@AutoConfigureMockMvc
class AccessRequestDtoTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void oldFieldNameStillAccepted() throws Exception {
        mockMvc.perform(post("/api/v1/access-requests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"visitorName":"Ivan","dateOfVisit":"2026-12-10"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.visitDate").value("2026-12-10"))
                .andExpect(jsonPath("$.dateOfVisit").doesNotExist());
    }

    @Test
    void newFieldNameAccepted() throws Exception {
        mockMvc.perform(post("/api/v1/access-requests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"visitorName":"Ivan","visitDate":"2026-12-11"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.visitDate").value("2026-12-11"))
                .andExpect(jsonPath("$.dateOfVisit").doesNotExist());
    }
}
