package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorLogoutServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    private DoctorLogoutServlet servlet;

    @BeforeEach
    void setup() {
        servlet = new DoctorLogoutServlet();
        when(req.getSession()).thenReturn(session);
    }

    @Test
    void testDoGet_DoctorLogout() throws ServletException, IOException {
        // Given
        when(session.getAttribute("doctorObj")).thenReturn("doctorObj");

        // When
        servlet.doGet(req, resp);

        // Then
        verify(session).removeAttribute("doctorObj");
        verify(session).setAttribute(anyString(), anyString());
        verify(resp).sendRedirect("doctor_login.jsp");
    }

    @Test
    void testDoGet_NoDoctorObj() throws ServletException, IOException {
        // Given
        when(session.getAttribute("doctorObj")).thenReturn(null);

        // When
        servlet.doGet(req, resp);

        // Then
        verify(session).removeAttribute("doctorObj");
        verify(session).setAttribute(anyString(), anyString());
        verify(resp).sendRedirect("doctor_login.jsp");
    }

    @Test
    void testDoGet_SessionException() throws ServletException, IOException {
        // Given
        when(req.getSession()).thenThrow(ServletException.class);

        // When
        assertThrows(ServletException.class, () -> servlet.doGet(req, resp));

        // Then
        verify(session, never()).removeAttribute(anyString());
        verify(session, never()).setAttribute(anyString(), anyString());
        verify(resp, never()).sendRedirect(anyString());
    }
}