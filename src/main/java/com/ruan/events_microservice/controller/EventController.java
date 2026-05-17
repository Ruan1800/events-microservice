package com.ruan.events_microservice.controller;

import com.ruan.events_microservice.domain.Event;
import com.ruan.events_microservice.service.EventService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

  @Autowired
  private EventService eventService;
  
  @GetMapping
  public List<Event> getAllEvents() {
    return eventService.getAllEvents();
  }
  
  @GetMapping("/upcoming")
  public List<Event> getUpcomingEvents() {
    return eventService.getUpcomingEvents();
  }

  






}
