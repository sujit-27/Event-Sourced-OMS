package com.event.oms.utils;

import com.event.oms.dto.OrderState;
import com.event.oms.model.Event;

import java.util.ArrayList;
import java.util.List;

public class EventReplayUtil {

    public static OrderState replayEvents(List<Event> events) {

        OrderState orderState = new OrderState();
        orderState.setStatus("CREATED");
        orderState.setItems(new ArrayList<>());

        for(Event event : events){

            switch (event.getType()) {

                case "Order Created" :
                    orderState.setStatus("CREATED");
                    break;

                case "Items Added" :
                    orderState.getItems().add(event.getPayload());
                    break;
            }
        }

        return orderState;
    }
}
