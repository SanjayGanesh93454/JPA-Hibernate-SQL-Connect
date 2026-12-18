
package jpa_hibernate_sql.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void testNotFoundException() {

        ResourceNotFoundException exception =
                new ResourceNotFoundException("Student not found");

        ResponseEntity<ErrorResponse> response =
                handler.handleNotFound(exception);

        assertEquals(
                HttpStatus.NOT_FOUND,
                response.getStatusCode()
        );

        assertEquals(
                "Student not found",
                response.getBody().message()
        );
    }

    @Test
    void testGeneralException() {

        Exception exception =
                new Exception("Database error");

        ResponseEntity<ErrorResponse> response =
                handler.handleGeneral(exception);

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR,
                response.getStatusCode()
        );

        assertEquals(
                "Something went wrong",
                response.getBody().message()
        );
    }
}
