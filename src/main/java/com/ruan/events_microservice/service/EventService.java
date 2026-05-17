package com.ruan.events_microservice.service;
import com.ruan.events_microservice.domain.Event;
import com.ruan.events_microservice.dtos.EmailRequestDTO;
import com.ruan.events_microservice.dtos.EventRequestDTO;
import com.ruan.events_microservice.repositories.EventRepository;
import com.ruan.events_microservice.repositories.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {

  @Autowired
  private EventRepository eventRepository;

  @Autowired
  private SubscriptionRepository subscriptionRepository;

  @Autowired
  private EmailServiceClient emailServiceClient;

  public List<Event> getAllEvents() {
    return eventRepository.findAll();
  }

  public List<Event> getUpcomingEvents() {
    return eventRepository.findUpcomingEvents(LocalDateTime.now());
  }

  public Event createEvent(EventRequestDTO eventRequest) {
    Event newEvent = new Event(eventRequest);
    return eventRepository.save(newEvent);
  }
  
  public void registerParticipant(String eventId, String participantEmail) {
    Event event = eventRepository.findById(eventId)
            .orElseThrow(() -> new RuntimeException("Event not found"));

    if (event.getRegisteredParticipants() < event.getMaxParticipants()) {
      event.setRegisteredParticipants(event.getRegisteredParticipants() + 1);
      eventRepository.save(event);
      
      emailServiceClient.sendEmail(new EmailRequestDTO(participantEmail, "Event Registration Confirmation", "You have successfully registered for the event: " + event.getTitle()));
    } else {
      throw new RuntimeException("Event is full");
    }
  }
  
}