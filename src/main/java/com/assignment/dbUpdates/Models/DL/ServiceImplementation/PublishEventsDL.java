package com.assignment.dbUpdates.Models.DL.ServiceImplementation;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.assignment.dbUpdates.Models.DL.Services.IPublishEventsDL;
import com.assignment.dbUpdates.Models.Repositories.OrderEventsRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PublishEventsDL implements IPublishEventsDL {
    private final OrderEventsRepository eventsRepository;
    private final SimpMessagingTemplate messagingTemplate;

    @Scheduled(fixedDelay = 1000)
    @Override
    public void PublishEvents() {


            var events =
                    eventsRepository.findByIsProcessedFalse();
            System.out.println(events.size());
            for (var event : events) {
                System.out.println(event);
                messagingTemplate.convertAndSend(
                        "/topic/orders",
                        event);

                event.setProcessed(true);

                eventsRepository.save(event);
            }
        }
}
    

