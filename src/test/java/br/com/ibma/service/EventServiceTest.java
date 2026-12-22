package br.com.ibma.service;

import br.com.ibma.model.Event;
import br.com.ibma.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @InjectMocks
    private EventService eventService;

    private Event event;

    @BeforeEach
    void setUp() {
        event = new Event();
        event.setId(1L);
        event.setTitle("Culto de Domingo");
        event.setDescription("Culto semanal");
    }

    @Test
    void findAll_ShouldReturnList() {
        when(eventRepository.findAll()).thenReturn(Arrays.asList(event));

        List<Event> result = eventService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Culto de Domingo");
        verify(eventRepository, times(1)).findAll();
    }

    @Test
    void findById_WhenExists_ShouldReturnEvent() {
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));

        Optional<Event> result = eventService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Culto de Domingo");
    }

    @Test
    void findById_WhenNotExists_ShouldReturnEmpty() {
        when(eventRepository.findById(2L)).thenReturn(Optional.empty());

        Optional<Event> result = eventService.findById(2L);

        assertThat(result).isEmpty();
    }

    @Test
    void save_ShouldReturnSavedEvent() {
        when(eventRepository.save(any(Event.class))).thenReturn(event);

        Event savedEvent = eventService.save(new Event());

        assertThat(savedEvent).isNotNull();
        assertThat(savedEvent.getId()).isEqualTo(1L);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(eventRepository).deleteById(1L);

        eventService.deleteById(1L);

        verify(eventRepository, times(1)).deleteById(1L);
    }

    @Test
    void update_WhenExists_ShouldUpdateAndReturn() {
        Event details = new Event();
        details.setTitle("Updated Title");

        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
        when(eventRepository.save(any(Event.class))).thenReturn(event);

        Event updated = eventService.update(1L, details);

        assertThat(updated.getTitle()).isEqualTo("Updated Title");
        verify(eventRepository).save(event);
    }

    @Test
    void update_WhenNotExists_ShouldThrowException() {
        when(eventRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> eventService.update(1L, new Event()));
    }
}
