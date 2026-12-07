package com.faultlab.inventory.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(AdminController.class)
class AdminControllerDisabledByDefaultTest {

    @Autowired
    MockMvc mvc;

    @Test
    void adminEndpointsAreNotRegisteredWithoutExplicitOptIn() throws Exception {
        mvc.perform(get("/admin/failure-mode")).andExpect(status().isNotFound());
    }
}
