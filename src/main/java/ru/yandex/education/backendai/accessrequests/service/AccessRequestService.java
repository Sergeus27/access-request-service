package ru.yandex.education.backendai.accessrequests.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.education.backendai.accessrequests.dto.AccessRequestDto;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

// TODO 1: Добавь аннотацию @Service над классом, чтобы Spring знал, что это сервис и его нужно создать.
@Service
public class AccessRequestService {

    // TODO 2: создай приватное финальное поле storage типа Map<UUID, AccessRequestDto>
    // Инициализируй его сразу: = new ConcurrentHashMap<>();
    // Это будет наша "база данных" в памяти.

    private final Map<UUID, AccessRequestDto> storage=new ConcurrentHashMap<UUID,AccessRequestDto>();

    // TODO 3: Перенеси сюда всю логику из Контроллера (create, getAll, getById, update, delete).
    // Методы должны быть публичными (public).
    // ВАЖНО: убери из методов все HTTP-аннотации (@PostMapping, @GetMapping и т.д.) и @ResponseStatus!
    // Сервис ничего не знает про HTTP, он просто возвращает объекты или кидает исключения.
    public AccessRequestDto create(AccessRequestDto dto) {
        dto.setId(UUID.randomUUID());
        storage.put(dto.getId(),dto);
        return dto; // замени на свою логику
    }

    public Collection<AccessRequestDto> getAll() {
        return storage.values();
    }

    public AccessRequestDto getById( UUID accessRequestId) {
        AccessRequestDto dto = storage.get(accessRequestId);
        if (dto == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "заявка не найдена");
        }
        return dto;
    }

    public AccessRequestDto update( UUID accessRequestId,  AccessRequestDto dto) {
        AccessRequestDto existingDto =storage.get(accessRequestId);
        if (existingDto==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "заявка не найдена");
        }
            existingDto.setVisitorName(dto.getVisitorName());
            existingDto.setDateOfVisit(dto.getDateOfVisit());

        return existingDto;
    }

    // TODO 6: DELETE /api/v1/access-requests/{accessRequestId} — удалить
    // Аннотации: @DeleteMapping("/{accessRequestId}") и @ResponseStatus(HttpStatus.NO_CONTENT)
    // Метод принимает @PathVariable UUID accessRequestId
    // Если нет в storage — кинь ResponseStatusException(NOT_FOUND).
    // Иначе удали: storage.remove(accessRequestId);
    // Метод должен быть void (ничего не возвращать).
    public void delete( UUID accessRequestId) {
        if (!storage.containsKey(accessRequestId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "заявка не найдена");
        }
            storage.remove(accessRequestId);

    }

}