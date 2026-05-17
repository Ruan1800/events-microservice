package com.ruan.events_microservice.exceptions;

public class EventNotFoundExeption extends RuntimeException {
          
        public EventNotFoundExeption() {
          super("event not found");
        }
        
        public EventNotFoundExeption( String message) {
            super(message);
        
    }
}
