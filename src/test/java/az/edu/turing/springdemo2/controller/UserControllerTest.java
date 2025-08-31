package az.edu.turing.springdemo2.controller;

import static az.edu.turing.springdemo2.common.TestConstants.USER_DTO;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import az.edu.turing.springdemo2.exception.DataNotFoundException;
import az.edu.turing.springdemo2.model.UserDto;
import az.edu.turing.springdemo2.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;


    @Test
    void testGetUserById_ShouldReturnUserDto() throws Exception {
        // Arrange

        Mockito.when(userService.getUserById(1L, "en")).thenReturn(USER_DTO);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get("/v1/users/1/details")
                        .header("lang", "en"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Test"));
    }


}
