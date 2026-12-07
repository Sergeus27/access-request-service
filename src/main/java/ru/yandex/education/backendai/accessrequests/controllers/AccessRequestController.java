package ru.yandex.education.backendai.accessrequests.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.education.backendai.accessrequests.dto.AccessRequestDto;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/v1/access-requests")
public class AccessRequestController {

    // TODO 1: создай приватное финальное поле storage типа Map<UUID, AccessRequestDto>
    // Инициализируй его сразу: = new ConcurrentHashMap<>();
    // Это будет наша "база данных" в памяти.
    private final Map<UUID, AccessRequestDto> storage=new ConcurrentHashMap<UUID,AccessRequestDto>();

    // TODO 2: POST /api/v1/access-requests — создать заявку
    // Аннотации: @PostMapping и @ResponseStatus(HttpStatus.CREATED)
    // Метод принимает @RequestBody AccessRequestDto
    // Внутри: сгенерируй UUID через UUID.randomUUID(), установи его в dto через setId(),
    // сохрани в storage через storage.put(dto.getId(), dto), верни dto.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccessRequestDto create(@RequestBody AccessRequestDto dto) {
       dto.setId(UUID.randomUUID());
       storage.put(dto.getId(),dto);
        return dto; // замени на свою логику
    }


    // TODO 3: GET /api/v1/access-requests — получить все заявки
    // Аннотация: @GetMapping
    // Верни все значения из storage: storage.values()
    @GetMapping
    public Collection<AccessRequestDto> getAll() {
        return storage.values();
    }


    // TODO 4: GET /api/v1/access-requests/{accessRequestId} — получить по ID
    // Аннотация: @GetMapping("/{accessRequestId}")
    // Метод принимает @PathVariable UUID accessRequestId
    // Если dto == null — кинь исключение: throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Заявка не найдена");
    // Иначе верни dto.
    @GetMapping("/{accessRequestId}")
    public AccessRequestDto getById(@PathVariable UUID accessRequestId) {
        AccessRequestDto dto = storage.get(accessRequestId);
        if (dto == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Заявка не найдена");
        }
        return dto;
    }


    // TODO 5: PUT /api/v1/access-requests/{accessRequestId} — обновить
    // Аннотация: @PutMapping("/{accessRequestId}")
    // Метод принимает @PathVariable UUID accessRequestId и @RequestBody AccessRequestDto dto
    // Найди существующий dto в storage. Если нет — кинь ResponseStatusException(NOT_FOUND).
    // Обнови поля: existing.setVisitorName(dto.getVisitorName()); existing.setDateOfVisit(dto.getDateOfVisit());
    // Верни existing.
    @PutMapping("/{accessRequestId}")
    public AccessRequestDto update(@PathVariable UUID accessRequestId, @RequestBody AccessRequestDto dto) {
    AccessRequestDto existingDto =storage.get(accessRequestId);
    if (existingDto==null){
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Заявка не найдена");
    }else{
        existingDto.setVisitorName(dto.getVisitorName());
        existingDto.setDateOfVisit(dto.getDateOfVisit());
    }
        return existingDto;
    }


    // TODO 6: DELETE /api/v1/access-requests/{accessRequestId} — удалить
    // Аннотации: @DeleteMapping("/{accessRequestId}") и @ResponseStatus(HttpStatus.NO_CONTENT)
    // Метод принимает @PathVariable UUID accessRequestId
    // Если нет в storage — кинь ResponseStatusException(NOT_FOUND).
    // Иначе удали: storage.remove(accessRequestId);
    // Метод должен быть void (ничего не возвращать).
    @DeleteMapping("/{accessRequestId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID accessRequestId) {
    if (!storage.containsKey(accessRequestId)){
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "запись не найдена");
    }else{
        storage.remove(accessRequestId);
    }
    }
}