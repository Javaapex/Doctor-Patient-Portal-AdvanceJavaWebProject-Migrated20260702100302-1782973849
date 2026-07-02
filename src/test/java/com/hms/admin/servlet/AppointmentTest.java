package com.hms.admin.servlet;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Date;

public class AppointmentTest {

    private Appointment appointment;

    @BeforeEach
    public void setup() {
        appointment = new Appointment();
    }

    @Test
    public void testDefaultConstructor() {
        Appointment defaultAppointment = new Appointment();
        assertEquals(0, defaultAppointment.getId());
        assertEquals(0, defaultAppointment.getUserId());
        assertEquals("", defaultAppointment.getFullName());
        assertEquals("", defaultAppointment.getGender());
        assertEquals("", defaultAppointment.getAge());
        assertEquals("", defaultAppointment.getAppointmentDate());
        assertEquals("", defaultAppointment.getEmail());
        assertEquals("", defaultAppointment.getPhone());
        assertEquals("", defaultAppointment.getDiseases());
        assertEquals(0, defaultAppointment.getDoctorId());
        assertEquals("", defaultAppointment.getAddress());
        assertEquals("", defaultAppointment.getStatus());
    }

    @Test
    public void testFullConstructor() {
        Appointment appointment = new Appointment(1, 1, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease1,Disease2", 1, "Address1", "Status1");
        assertEquals(1, appointment.getId());
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease1,Disease2", appointment.getDiseases());
        assertEquals(1, appointment.getDoctorId());
        assertEquals("Address1", appointment.getAddress());
        assertEquals("Status1", appointment.getStatus());
    }

    @Test
    public void testGetId() {
        appointment.setId(1);
        assertEquals(1, appointment.getId());
    }

    @Test
    public void testSetId() {
        appointment.setId(1);
        assertEquals(1, appointment.getId());
    }

    @Test
    public void testGetUserId() {
        appointment.setUserId(1);
        assertEquals(1, appointment.getUserId());
    }

    @Test
    public void testSetUserId() {
        appointment.setUserId(1);
        assertEquals(1, appointment.getUserId());
    }

    @Test
    public void testGetFullName() {
        appointment.setFullName("John Doe");
        assertEquals("John Doe", appointment.getFullName());
    }

    @Test
    public void testSetFullName() {
        appointment.setFullName("John Doe");
        assertEquals("John Doe", appointment.getFullName());
    }

    @Test
    public void testGetGender() {
        appointment.setGender("Male");
        assertEquals("Male", appointment.getGender());
    }

    @Test
    public void testSetGender() {
        appointment.setGender("Male");
        assertEquals("Male", appointment.getGender());
    }

    @Test
    public void testGetAge() {
        appointment.setAge("30");
        assertEquals("30", appointment.getAge());
    }

    @Test
    public void testSetAge() {
        appointment.setAge("30");
        assertEquals("30", appointment.getAge());
    }

    @Test
    public void testGetAppointmentDate() {
        appointment.setAppointmentDate("2022-01-01");
        assertEquals("2022-01-01", appointment.getAppointmentDate());
    }

    @Test
    public void testSetAppointmentDate() {
        appointment.setAppointmentDate("2022-01-01");
        assertEquals("2022-01-01", appointment.getAppointmentDate());
    }

    @Test
    public void testGetEmail() {
        appointment.setEmail("john@example.com");
        assertEquals("john@example.com", appointment.getEmail());
    }

    @Test
    public void testSetEmail() {
        appointment.setEmail("john@example.com");
        assertEquals("john@example.com", appointment.getEmail());
    }

    @Test
    public void testGetPhone() {
        appointment.setPhone("1234567890");
        assertEquals("1234567890", appointment.getPhone());
    }

    @Test
    public void testSetPhone() {
        appointment.setPhone("1234567890");
        assertEquals("1234567890", appointment.getPhone());
    }

    @Test
    public void testGetDiseases() {
        appointment.setDiseases("Disease1,Disease2");
        assertEquals("Disease1,Disease2", appointment.getDiseases());
    }

    @Test
    public void testSetDiseases() {
        appointment.setDiseases("Disease1,Disease2");
        assertEquals("Disease1,Disease2", appointment.getDiseases());
    }

    @Test
    public void testGetDoctorId() {
        appointment.setDoctorId(1);
        assertEquals(1, appointment.getDoctorId());
    }

    @Test
    public void testSetDoctorId() {
        appointment.setDoctorId(1);
        assertEquals(1, appointment.getDoctorId());
    }

    @Test
    public void testGetAddress() {
        appointment.setAddress("Address1");
        assertEquals("Address1", appointment.getAddress());
    }

    @Test
    public void testSetAddress() {
        appointment.setAddress("Address1");
        assertEquals("Address1", appointment.getAddress());
    }

    @Test
    public void testGetStatus() {
        appointment.setStatus("Status1");
        assertEquals("Status1", appointment.getStatus());
    }

    @Test
    public void testSetStatus() {
        appointment.setStatus("Status1");
        assertEquals("Status1", appointment.getStatus());
    }
}