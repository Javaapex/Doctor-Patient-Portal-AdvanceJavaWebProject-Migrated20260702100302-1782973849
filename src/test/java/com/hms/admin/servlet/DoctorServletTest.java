package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorServlet doctorServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("password")).thenReturn("password123");
        when(request.getSession()).thenReturn(session);
        when(dbConnection.getConn()).thenReturn(null);
    }

    @Test
    public void testDoPost_SuccesfulRegistration() throws ServletException, IOException {
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);
        doctorServlet.doPost(request, response);
        assertEquals("Doctor added Successfully", session.getAttribute("successMsg"));
    }

    @Test
    public void testDoPost_UnsuccessfulRegistration() throws ServletException, IOException {
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(false);
        doctorServlet.doPost(request, response);
        assertEquals("Something went wrong on server!", session.getAttribute("errorMsg"));
    }

    @Test
    public void testDoPost_NullFullName() throws ServletException, IOException {
        when(request.getParameter("fullName")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyQualification() throws ServletException, IOException {
        when(request.getParameter("qualification")).thenReturn("");
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullPhone() throws ServletException, IOException {
        when(request.getParameter("phone")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_DBConnectionFailure() throws ServletException, IOException {
        when(dbConnection.getConn()).thenThrow(new RuntimeException("DB Connection failed"));
        assertThrows(RuntimeException.class, () -> doctorServlet.doPost(request, response));
    }
}