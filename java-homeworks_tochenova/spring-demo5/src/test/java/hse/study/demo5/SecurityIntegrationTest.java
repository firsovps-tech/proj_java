package hse.study.demo5;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

@SpringBootTest @AutoConfigureMockMvc
class SecurityIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired UserDetailsService users;
    @Autowired PasswordEncoder passwordEncoder;

    @Test
    void checkAnnaPassword() {
        UserDetails anna = users.loadUserByUsername("anna");

        System.out.println("Password hash: " + anna.getPassword());
        System.out.println(
                "Password matches: " +
                        passwordEncoder.matches("anna123", anna.getPassword())
        );
    }

    @Test void secretRequiresAdmin() throws Exception {
        mvc.perform(get("/api/secret")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/secret").with(httpBasic("anna","anna123"))).andExpect(status().isForbidden());
        mvc.perform(get("/api/secret").with(httpBasic("kate","kate123"))).andExpect(status().isOk());
    }
    @Test void profileOnlyOwnerCanRead() throws Exception {
        mvc.perform(get("/api/profile/anna").with(httpBasic("anna","anna123"))).andExpect(status().isOk());
        mvc.perform(get("/api/profile/kate").with(httpBasic("anna","anna123"))).andExpect(status().isForbidden());
    }


}
