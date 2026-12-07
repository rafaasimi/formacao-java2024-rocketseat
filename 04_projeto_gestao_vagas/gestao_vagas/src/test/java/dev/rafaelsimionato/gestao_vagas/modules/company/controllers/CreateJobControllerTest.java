package dev.rafaelsimionato.gestao_vagas.modules.company.controllers;

import dev.rafaelsimionato.gestao_vagas.modules.company.dtos.CreateJobDTO;
import dev.rafaelsimionato.gestao_vagas.modules.company.entities.CompanyEntity;
import dev.rafaelsimionato.gestao_vagas.modules.company.repositories.CompanyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static dev.rafaelsimionato.gestao_vagas.utils.TestUtils.generateToken;
import static dev.rafaelsimionato.gestao_vagas.utils.TestUtils.objectToJson;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class CreateJobControllerTest {

    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private CompanyRepository companyRepository;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    @DisplayName("Deve ser possível criar uma nova vaga")
    public void shouldBeAbleToCreateANewJob() throws Exception {

        var company = CompanyEntity.builder()
                .description("DESCRIPTION_TESTE")
                .email("EMAIL@TESTE.COM")
                .name("NAME_TESTE")
                .password("PASSWORD_TESTE")
                .username("USERNAME_TESTE")
                .build();

        company = companyRepository.saveAndFlush(company);

        var createJobDTO = CreateJobDTO.builder()
                .benefits("BENEFITS_TESTE")
                .description("DESCRIPTION_TESTE")
                .level("LEVEL_TESTE")
                .build();

        mockMvc.perform(MockMvcRequestBuilders.post("/company/job/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectToJson(createJobDTO))
                        .header("Authorization", generateToken(company.getId(), "gestaovagas_company#123"))
                )
                .andExpect(MockMvcResultMatchers.status().isCreated());
    }


}
