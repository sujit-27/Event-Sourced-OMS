package com.event.oms.service;

import com.event.oms.dto.ItemPayload;
import com.event.oms.dto.OrderState;
import com.event.oms.exceptions.BadRequestException;
import com.event.oms.model.Event;
import com.event.oms.repository.EventRepository;
import com.event.oms.utils.EventReplayUtil;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final EventRepository eventRepository;

    public OrderService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public void createOrder(@Valid String orderId) {

        Event event = new Event();
        event.setEventId(UUID.randomUUID().toString());
        event.setOrderId(orderId);
        event.setType("Order Created");
        event.setTimestamp(Instant.now());

        eventRepository.save(event);
    }

    public void addItems(String orderId, ItemPayload payload) throws BadRequestException {

        List<Event> events = eventRepository.findByOrderIdOrderByTimestampAsc(orderId);
        boolean orderCreated = events.stream()
                .anyMatch(e -> e.getType().equals("Order Created"));

        if (!orderCreated) {
            throw new BadRequestException("Order must be created before adding items");
        }

        if(payload.getQuantity() <= 0) {
            throw new BadRequestException("Invalid Quantity");
        }

        Event event = new Event();
        event.setEventId(UUID.randomUUID().toString());
        event.setOrderId(orderId);
        event.setType("Items Added");
        event.setPayload(payload);
        event.setTimestamp(Instant.now());

        eventRepository.save(event);
    }

    public OrderState getOrder(String orderId) throws BadRequestException {
        List<Event> events = eventRepository.findByOrderIdOrderByTimestampAsc(orderId);

        if(events.isEmpty()) {
            throw new BadRequestException("Order does not exists");
        }
        return EventReplayUtil.replayEvents(events);
    }
}
