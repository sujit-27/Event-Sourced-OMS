package com.event.oms.controller;

import com.event.oms.dto.ItemPayload;
import com.event.oms.dto.OrderState;
import com.event.oms.exceptions.BadRequestException;
import com.event.oms.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestParam @Valid String orderId) {
        orderService.createOrder(orderId);
        return ResponseEntity.status(HttpStatus.CREATED).body("ORDER CREATED");
    }

    @PostMapping("/{id}/items")
    public ResponseEntity<String> addItems(@PathVariable String id, @RequestBody ItemPayload payload) throws BadRequestException {
        orderService.addItems(id,payload);
        return ResponseEntity.status(HttpStatus.OK).body("ITEMS ADDED");
    }

    @GetMapping("/{id}")
    public OrderState getOrder(@PathVariable String id) throws BadRequestException {
        return orderService.getOrder(id);
    }


}
