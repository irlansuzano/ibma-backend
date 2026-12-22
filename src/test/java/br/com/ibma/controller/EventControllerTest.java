package br.com.ibma.controller;

import br.com.ibma.model.Event;
import br.com.ibma.security.JwtService;
import br.com.ibma.service.EventService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EventController.class)
@AutoConfigureMockMvc(addFilters = false) // Desabilita filtros para simplificar testes de controller se necessário, ou use WithMockUser
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventService eventService;

    @MockBean
    private JwtService jwtService; // Necessário porque o SecurityConfig o utiliza

    @Test
    @WithMockUser
    void getAllEvents_ShouldReturnList() throws Exception {
        Event event = new Event();
        event.setTitle("Test Event");
        
        when(eventService.findAll()).thenReturn(Arrays.asList(event));

        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Test Event"));
    }

    @Test
    @WithMockUser
    void getEventById_WhenExists_ShouldReturnEvent() throws Exception {
        Event event = new Event();
        event.setId(1L);
        event.setTitle("Test Event");

        when(eventService.findById(1L)).thenReturn(Optional.of(event));

        mockMvc.perform(get("/api/events/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Event"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createEvent_ShouldReturnCreatedEvent() throws Exception {
        Event event = new Event();
        event.setTitle("New Event");
        event.setDescription("Description");

        when(eventService.save(any(Event.class))).thenReturn(event);

        mockMvc.perform(post("/api/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\": \"New Event\", \"description\": \"Description\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("New Event"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void deleteEvent_ShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/events/1"))
                .andExpect(status().isNoContent());
    }
}
