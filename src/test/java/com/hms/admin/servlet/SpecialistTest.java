package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    void testDefaultConstructor() {
        Specialist defaultSpecialist = new Specialist();
        assertEquals(0, defaultSpecialist.getId());
        assertEquals(null, defaultSpecialist.getSpecialistName());
    }

    @Test
    void testParameterizedConstructor() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals(1, specialist.getId());
        assertEquals("John Doe", specialist.getSpecialistName());
    }

    @Test
    void testGetId() {
        specialistInstance.setId(10);
        assertEquals(10, specialistInstance.getId());
    }

    @Test
    void testSetId() {
        specialistInstance.setId(20);
        assertEquals(20, specialistInstance.getId());
    }

    @Test
    void testGetSpecialistName() {
        specialistInstance.setSpecialistName("Jane Doe");
        assertEquals("Jane Doe", specialistInstance.getSpecialistName());
    }

    @Test
    void testSetSpecialistName() {
        specialistInstance.setSpecialistName("Bob Smith");
        assertEquals("Bob Smith", specialistInstance.getSpecialistName());
    }

    @Test
    void testNullId() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setId(null));
    }

    @Test
    void testNullSpecialistName() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setSpecialistName(null));
    }
}