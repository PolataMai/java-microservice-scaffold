package dev.example.workitemservice.interfaces.rest;

import dev.example.workitemservice.application.WorkItemApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/work-items")
public class WorkItemController {

    private final WorkItemApplicationService applicationService;

    public WorkItemController(WorkItemApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkItemResponse create(@Valid @RequestBody CreateWorkItemRequest request) {
        return WorkItemResponse.from(applicationService.create(request.title()));
    }

    @GetMapping("/{id}")
    public WorkItemResponse find(@PathVariable String id) {
        return WorkItemResponse.from(applicationService.find(id));
    }

    @PostMapping("/{id}/complete")
    public WorkItemResponse complete(@PathVariable String id) {
        return WorkItemResponse.from(applicationService.complete(id));
    }
}
