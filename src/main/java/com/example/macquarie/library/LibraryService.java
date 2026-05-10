package com.example.macquarie.library;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class LibraryService {

    private final Map<Long,LibraryResource> resourceMap = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);
    private final AtomicLong bookSeq = new AtomicLong(1);
    private final AtomicLong diskSeq = new AtomicLong(1);

    public ResourceResponse addBook(ResourceDetail resourceDetail){

        Long resourceId = sequence.getAndIncrement();
        LibraryResource libraryResource = new LibraryResource(resourceId,resourceDetail.resourceType(),resourceDetail.name(), LocalDate.now(),getLocation(resourceDetail.resourceType()));
        resourceMap.putIfAbsent(resourceId,libraryResource);
        return toResponse(libraryResource);
    }

    private ResourceResponse toResponse(LibraryResource libraryResource) {
        return new ResourceResponse(libraryResource.id(),libraryResource.resourceType(),libraryResource.name(),libraryResource.date(),libraryResource.location());
    }

    private String getLocation(ResourceType resourceType){
        return switch(resourceType) {
            case  BOOK -> "BOOK-" + bookSeq.getAndIncrement();
            case DISK -> "DISK-" + diskSeq.getAndIncrement();
        };
    }

    public List<ResourceResponse> getByRange(Long fromId, Long toId) {
        if(fromId.compareTo(toId) > 0 ){
            throw new InvalidRangeException("Range Invalid from : " + fromId + " to : " + toId);
        }
        return resourceMap.entrySet().stream()
                .filter( k -> k.getKey() >= fromId && k.getKey() <= toId)
                .map(entry -> toResponse(entry.getValue()))
                .collect(Collectors.toList());

    }
}

