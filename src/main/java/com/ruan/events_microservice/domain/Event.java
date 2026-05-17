package com.ruan.events_microservice.domain;

import com.ruan.events_microservice.dtos.EventRequestDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "event")
@Table(name = "event")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Event {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;
  private int maxParticipants;
  private int registeredParticipants;
  private String date;
  private String title;
  private String description;

  public Event(EventRequestDTO eventRequest) {
    this.maxParticipants = eventRequest.maxParticipants();
    this.registeredParticipants = eventRequest.registeredParticipants();
    this.date = eventRequest.date();
    this.title = eventRequest.title();
    this.description = eventRequest.description();
  }
}