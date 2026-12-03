package hexlet.code.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import hexlet.code.model.User;
import hexlet.code.repository.UserRepository;
import hexlet.code.util.ModelGenerator;
import java.util.HashMap;
import java.util.Map;
import org.instancio.Instancio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class UsersControllerTest {

    @Autowired private MockMvc mockMvc;

    @Autowired private UserRepository userRepository;

    @Autowired private ModelGenerator modelGenerator;

    @Autowired private ObjectMapper om;

    @Autowired private PasswordEncoder passwordEncoder;

    private User testUser;

    @BeforeEach
    public void setUp() {
        userRepository.deleteAll();
        testUser = Instancio.of(modelGenerator.getUserModel()).create();
        userRepository.save(testUser);
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> readMap(String body) {
        return om.readValue(body, Map.class);
    }

    @Test
    void testIndex() throws Exception {
        var result = mockMvc.perform(get("/api/users")).andExpect(status().isOk()).andReturn();
        var body = result.getResponse().getContentAsString();

        var users = om.readValue(body, Object[].class);
        assertThat(users).hasSize(1);

        var user = readMap(body.substring(1, body.length() - 1));
        assertThat(user.get("id")).isEqualTo(testUser.getId().intValue());
        assertThat(user.get("email")).isEqualTo(testUser.getEmail());
        assertThat(user.get("firstName")).isEqualTo(testUser.getFirstName());
        assertThat(user.get("lastName")).isEqualTo(testUser.getLastName());
        assertThat(user).doesNotContainKeys("password", "passwordDigest");
    }

    @Test
    void testShow() throws Exception {
        var result =
                mockMvc.perform(get("/api/users/" + testUser.getId()))
                        .andExpect(status().isOk())
                        .andReturn();
        var user = readMap(result.getResponse().getContentAsString());

        assertThat(user.get("id")).isEqualTo(testUser.getId().intValue());
        assertThat(user.get("email")).isEqualTo(testUser.getEmail());
        assertThat(user.get("firstName")).isEqualTo(testUser.getFirstName());
        assertThat(user.get("lastName")).isEqualTo(testUser.getLastName());
        assertThat(user).doesNotContainKeys("password", "passwordDigest");
    }

    @Test
    void testShowNotFound() throws Exception {
        mockMvc.perform(get("/api/users/999999")).andExpect(status().isNotFound());
    }

    @Test
    void testCreate() throws Exception {
        var data = new HashMap<String, String>();
        data.put("email", "jack@google.com");
        data.put("firstName", "Jack");
        data.put("lastName", "Jons");
        data.put("password", "some-password");

        var request =
                post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data));

        var result = mockMvc.perform(request).andExpect(status().isCreated()).andReturn();
        var user = readMap(result.getResponse().getContentAsString());

        assertThat(user.get("email")).isEqualTo("jack@google.com");
        assertThat(user.get("firstName")).isEqualTo("Jack");
        assertThat(user.get("lastName")).isEqualTo("Jons");
        assertThat(user.get("id")).isNotNull();
        assertThat(user.get("createdAt")).isNotNull();
        assertThat(user).doesNotContainKeys("password", "passwordDigest");

        var saved = userRepository.findByEmail("jack@google.com").orElse(null);
        assertNotNull(saved);
        assertThat(saved.getPasswordDigest()).isNotEqualTo("some-password");
        assertThat(passwordEncoder.matches("some-password", saved.getPasswordDigest())).isTrue();
    }

    @Test
    void testCreateWithInvalidData() throws Exception {
        var data = new HashMap<String, String>();
        data.put("email", "not-an-email");
        data.put("password", "ab");

        var request =
                post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data));

        mockMvc.perform(request).andExpect(status().isBadRequest());
    }

    @Test
    void testCreateWithoutEmail() throws Exception {
        var data = new HashMap<String, String>();
        data.put("password", "some-password");

        var request =
                post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data));

        mockMvc.perform(request).andExpect(status().isBadRequest());
    }

    @Test
    void testUpdate() throws Exception {
        var data = new HashMap<String, String>();
        data.put("email", "jack@yahoo.com");
        data.put("password", "new-password");

        var request =
                put("/api/users/" + testUser.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data));

        var result = mockMvc.perform(request).andExpect(status().isOk()).andReturn();
        var user = readMap(result.getResponse().getContentAsString());

        assertThat(user.get("email")).isEqualTo("jack@yahoo.com");
        assertThat(user.get("firstName")).isEqualTo(testUser.getFirstName());
        assertThat(user.get("lastName")).isEqualTo(testUser.getLastName());

        var saved = userRepository.findById(testUser.getId()).orElseThrow();
        assertThat(saved.getEmail()).isEqualTo("jack@yahoo.com");
        assertThat(passwordEncoder.matches("new-password", saved.getPasswordDigest())).isTrue();
    }

    @Test
    void testUpdateWithInvalidData() throws Exception {
        var data = new HashMap<String, String>();
        data.put("email", "not-an-email");

        var request =
                put("/api/users/" + testUser.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data));

        mockMvc.perform(request).andExpect(status().isBadRequest());
    }

    @Test
    void testUpdateNotFound() throws Exception {
        var data = new HashMap<String, String>();
        data.put("firstName", "Mike");

        var request =
                put("/api/users/999999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data));

        mockMvc.perform(request).andExpect(status().isNotFound());
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/users/" + testUser.getId())).andExpect(status().isNoContent());

        assertThat(userRepository.findById(testUser.getId())).isEmpty();
    }

    @Test
    void testDeleteNotFound() throws Exception {
        mockMvc.perform(delete("/api/users/999999")).andExpect(status().isNotFound());
    }
}
