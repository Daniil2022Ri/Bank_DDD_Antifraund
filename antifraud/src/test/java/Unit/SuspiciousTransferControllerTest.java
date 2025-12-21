package Unit;

import config.TestConstants;
import controller.SuspiciousTransferController;
import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import exeptionsHanling.EntityNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import service.SuspiciousTransferService;

import java.util.List;

import static config.ApplicationConstant.TYPE_CARD;
import static config.TestConstants.ID_VALID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тесты SuspiciousTransferController")
class SuspiciousTransferControllerTest {

    @Mock
    private SuspiciousTransferService service;

    @InjectMocks
    private SuspiciousTransferController controller;

    @Test
    @DisplayName("POST /card — успешное создание")
    void createCard_success() {
        SuspiciousCardTransferDto dto = cardDto();
        when(service.createCard(dto)).thenReturn(dto);

        ResponseEntity<SuspiciousCardTransferDto> response = controller.createCard(dto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(dto, response.getBody());
        verify(service).createCard(dto);
    }

    @Test
    @DisplayName("POST /phone — успешное создание")
    void createPhone_success() {
        SuspiciousPhoneTransferDto dto = phoneDto();
        when(service.createPhone(dto)).thenReturn(dto);

        ResponseEntity<SuspiciousPhoneTransferDto> response = controller.createPhone(dto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(dto, response.getBody());
        verify(service).createPhone(dto);
    }

    @Test
    @DisplayName("POST /account — успешное создание")
    void createAccount_success() {
        SuspiciousAccountTransferDto dto = accountDto();
        when(service.createAccount(dto)).thenReturn(dto);

        ResponseEntity<SuspiciousAccountTransferDto> response = controller.createAccount(dto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(dto, response.getBody());
        verify(service).createAccount(dto);
    }

    @Test
    @DisplayName("PUT /card/{id} — успешное обновление")
    void updateCard_success() {
        SuspiciousCardTransferDto dto = cardDto().toBuilder().blocked(true).build();
        when(service.updateCard(ID_VALID, dto)).thenReturn(dto);

        ResponseEntity<SuspiciousCardTransferDto> response = controller.updateCard(ID_VALID, dto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isBlocked());
        verify(service).updateCard(ID_VALID, dto);
    }

    @Test
    @DisplayName("DELETE /card/{id} — успешное удаление")
    void deleteCard_success() {
        doNothing().when(service).deleteSuspiciousTransfer(ID_VALID, TYPE_CARD);

        ResponseEntity<Void> response = controller.deleteCard(ID_VALID);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service).deleteSuspiciousTransfer(ID_VALID, TYPE_CARD);
    }

    @Test
    @DisplayName("GET /card — получение списка")
    void getAllCards_returnsList() {
        List<SuspiciousCardTransferDto> list = List.of(cardDto());
        when(service.getAllCards()).thenReturn(list);

        ResponseEntity<List<SuspiciousCardTransferDto>> response = controller.getAllCards();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        verify(service).getAllCards();
    }


    @Test
    @DisplayName("GET /card/{id} — получение по ID")
    void getCardById_success() {
        SuspiciousCardTransferDto dto = cardDto();
        when(service.getCardById(TestConstants.ID_VALID)).thenReturn(dto);

        ResponseEntity<SuspiciousCardTransferDto> response = controller.getCardById(TestConstants.ID_VALID);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
        verify(service).getCardById(TestConstants.ID_VALID);
    }

    private SuspiciousCardTransferDto cardDto() {
        return SuspiciousCardTransferDto.builder()
                .id(TestConstants.ID_VALID)
                .blocked(TestConstants.BLOCKED_FALSE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

    @Test
    @DisplayName("PUT /card/{id} — не найден -> 404")
    void updateCard_NotFound() {
        SuspiciousCardTransferDto dto = cardDto();

        when(service.updateCard(ID_VALID, dto))
                .thenThrow(new EntityNotFoundException("Карта не найдена"));

        assertThrows(EntityNotFoundException.class, () ->
                controller.updateCard(ID_VALID, dto)
        );
    }

    @Test
    @DisplayName("DELETE /card/{id} — не найден -> исключение")
    void deleteCard_NotFound() {
        doThrow(new EntityNotFoundException("Не найдено"))
                .when(service).deleteSuspiciousTransfer(ID_VALID, TYPE_CARD);

        assertThrows(EntityNotFoundException.class, () ->
                controller.deleteCard(ID_VALID)
        );
    }

    @Test
    @DisplayName("GET /card/{id} — не найден -> 404")
    void getCardById_NotFound() {
        when(service.getCardById(ID_VALID))
                .thenThrow(new EntityNotFoundException("Не найдено"));

        assertThrows(EntityNotFoundException.class, () ->
                controller.getCardById(ID_VALID)
        );
    }

    private SuspiciousPhoneTransferDto phoneDto() {
        return SuspiciousPhoneTransferDto.builder()
                .id(TestConstants.ID_VALID)
                .blocked(TestConstants.BLOCKED_FALSE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

    private SuspiciousAccountTransferDto accountDto() {
        return SuspiciousAccountTransferDto.builder()
                .id(TestConstants.ID_VALID)
                .blocked(TestConstants.BLOCKED_FALSE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

}
