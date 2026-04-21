package com.event.oms.repository;

import com.event.oms.model.Event;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends MongoRepository<Event,String> {

    List<Event> findByOrderIdOrderByTimestampAsc(String orderId);

    boolean existsByEventId(String eventId);
}
