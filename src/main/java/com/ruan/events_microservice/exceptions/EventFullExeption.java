package com.ruan.events_microservice.exceptions;

public class EventFullExeption extends RuntimeException {
          
        public EventFullExeption() {
          super("event is full");
        }
        
        public EventFullExeption( String message) {
            super(message);
        
    }
}
