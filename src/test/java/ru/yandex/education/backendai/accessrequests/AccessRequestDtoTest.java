package ru.yandex.education.backendai.accessrequests;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.yandex.education.backendai.accessrequests.controllers.AccessRequestController;
import ru.yandex.education.backendai.accessrequests.service.AccessRequestService;

@WebMvcTest(AccessRequestController.class)
class AccessRequestDtoTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccessRequestService service;
    // TODO: напиши два теста по шаблону ниже:
    //   1) oldFieldNameStillAccepted — тело с "dateOfVisit":"2026-12-10"
    //   2) newFieldNameAccepted      — тело с "visitDate":"2026-12-11"
    // В обоих: ожидаем status().isCreated()
    //          и jsonPath("$.visitDate").value("...")

    @Test
    void oldFieldNameStillAccepted() throws Exception {
        mockMvc.perform(post("/api/v1/access-requests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {"visitorName":"Ivan","dateOfVisit":"2026-12-10"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dateOfVisit").value("2026-12-10"));
    }

    @Test
    void newFieldNameAccepted() throws Exception {
        mockMvc.perform(post("/api/v1/access-requests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {"visitorName":"Ivan","dateOfVisit":"2026-12-10"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.visitDate").value("2026-12-11"));
    }
}