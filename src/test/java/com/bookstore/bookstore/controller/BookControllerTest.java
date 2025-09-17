package com.bookstore.bookstore.controller;
import com.bookstore.bookstore.model.BookRequest;
import com.bookstore.bookstore.repository.BookRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class BookControllerTest {
@Autowired
private BookRepository bookRepository;
    @Container
    static MySQLContainer mySQLContainer=new MySQLContainer("mysql:8.0.4").
            withUsername("root")
            .withDatabaseName("test")
            .withPassword("root");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mySQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", mySQLContainer::getUsername);
        registry.add("spring.datasource.password", mySQLContainer::getPassword);

    }
    @BeforeAll
    static void beforeAll(){
        mySQLContainer.start();
    }
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

@Test
void shouldCreateBook() throws Exception {
    BookRequest bookRequest = new BookRequest();
    bookRequest.setName("Spring Boot");
   bookRequest.setBookCode("hqlp98hd");
   bookRequest.setDescription("hqlp98hd");
   bookRequest.setIcon("hqlp98hd");
   bookRequest.setAuthor("hqlp98hd");
   bookRequest.setPublisher("hqlp98hd");
    bookRequest.setAuthor("Robert C. Martin");
    bookRequest.setCategory("hqlp98hd");
    bookRequest.setPrice(42.99);

    mockMvc.perform(post("/book/create")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(bookRequest)))
            .andExpect(status().isOk());
    assertEquals(1, bookRepository.count());
    assertEquals("hqlp98hd", bookRepository.findAll().get(0).getBookCode());
}
}