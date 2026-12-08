package ru.yandex.education.backendai.accessrequests.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.yandex.education.backendai.accessrequests.dto.AccessRequestDto;
import ru.yandex.education.backendai.accessrequests.service.AccessRequestService;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/access-requests")
public class AccessRequestController {

    // TODO 1: УБРАТЬ поле storage (оно теперь в сервисе)
    // TODO 2: Добавить приватное финальное поле service
    private final AccessRequestService service;

    // TODO 3: Написать конструктор, который принимает сервис и сохраняет в поле
    public AccessRequestController(AccessRequestService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccessRequestDto create(@RequestBody AccessRequestDto dto) {
        return service.create(dto);
    }

    @GetMapping
    public Collection<AccessRequestDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{accessRequestId}")
    public AccessRequestDto getById(@PathVariable UUID accessRequestId) {
        return service.getById(accessRequestId);
    }

    @PutMapping("/{accessRequestId}")
    public AccessRequestDto update(@PathVariable UUID accessRequestId, @RequestBody AccessRequestDto dto) {
        return service.update(accessRequestId, dto);
    }

    @DeleteMapping("/{accessRequestId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID accessRequestId) {
        service.delete(accessRequestId);
    }
}