package com.example.bai02.controler;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CustomerControllerTest {

    @Test
    void createCustomerShouldReturnCreated() {
        CustomerController controller = new CustomerController();
        CustomerController.Customer request = new CustomerController.Customer(null, "Nguyen Van A", "a@example.com");

        ResponseEntity<CustomerController.Customer> response = controller.createCustomer(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("Nguyen Van A", response.getBody().getName());
        assertEquals("a@example.com", response.getBody().getEmail());
    }

    @Test
    void updateExistingCustomerShouldReturnOk() {
        CustomerController controller = new CustomerController();
        controller.createCustomer(new CustomerController.Customer(null, "Original", "old@example.com"));

        ResponseEntity<CustomerController.Customer> response = controller.updateCustomer(
                1L,
                new CustomerController.Customer(null, "Updated", "new@example.com")
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("Updated", response.getBody().getName());
        assertEquals("new@example.com", response.getBody().getEmail());
    }

    @Test
    void updateMissingCustomerShouldReturnNotFound() {
        CustomerController controller = new CustomerController();

        ResponseEntity<CustomerController.Customer> response = controller.updateCustomer(
                999L,
                new CustomerController.Customer(null, "Missing", "missing@example.com")
        );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
