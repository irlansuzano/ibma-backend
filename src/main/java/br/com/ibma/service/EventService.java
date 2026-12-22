package br.com.ibma.service;

import br.com.ibma.model.Event;
import br.com.ibma.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    @Transactional(readOnly = true)
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Event> findFavorites() {
        return eventRepository.findByIsFavoriteTrue();
    }

    @Transactional(readOnly = true)
    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    @Transactional
    public Event save(Event event) {
        return eventRepository.save(event);
    }

    @Transactional
    public Event update(Long id, Event eventDetails) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        
        event.setTitle(eventDetails.getTitle());
        event.setDescription(eventDetails.getDescription());
        event.setLongDescription(eventDetails.getLongDescription());
        event.setDate(eventDetails.getDate());
        event.setImage(eventDetails.getImage());
        event.setLocation(eventDetails.getLocation());
        event.setFavorite(eventDetails.isFavorite());
        event.setHomeDescription(eventDetails.getHomeDescription());
        event.setRegistrationOpen(eventDetails.isRegistrationOpen());
        if (eventDetails.getMinistry() != null) {
            event.setMinistry(eventDetails.getMinistry());
        }
        
        return eventRepository.save(event);
    }

    @Transactional
    public void deleteById(Long id) {
        eventRepository.deleteById(id);
    }
}
