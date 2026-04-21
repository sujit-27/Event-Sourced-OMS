package com.event.oms.dto;

import java.util.List;
import java.util.Map;

public class OrderState {

    private String status;
    private List<ItemPayload> items;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ItemPayload> getItems() {
        return items;
    }

    public void setItems(List<ItemPayload> items) {
        this.items = items;
    }
}
