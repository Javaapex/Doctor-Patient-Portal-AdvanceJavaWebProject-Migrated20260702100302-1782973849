package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
public class DoctorEditProfileServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorEditProfileServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("doctorId")).thenReturn("1");
    }

    @Test
    public void testDoPost_SuccessfulUpdate() throws Exception {
        // Arrange
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "");
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);
        when(doctorDAO.getDoctorById(1)).thenReturn(doctor);

        // Act
        servlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("doctor/edit_profile.jsp");
        verify(request).getSession().setAttribute("successMsgForD", "Doctor update Successfully");
        verify(request).getSession().setAttribute("doctorObj", doctor);
    }

    @Test
    public void testDoPost_UnsuccessfulUpdate() throws Exception {
        // Arrange
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "");
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(false);

        // Act
        servlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("doctor/edit_profile.jsp");
        verify(request).getSession().setAttribute("errorMsgForD", "Something went wrong on server!");
    }

    @Test
    public void testDoPost_NullRequestParameters() throws Exception {
        // Arrange
        when(request.getParameter("fullName")).thenReturn(null);
        when(request.getParameter("dateOfBirth")).thenReturn(null);
        when(request.getParameter("qualification")).thenReturn(null);
        when(request.getParameter("specialist")).thenReturn(null);
        when(request.getParameter("email")).thenReturn(null);
        when(request.getParameter("phone")).thenReturn(null);
        when(request.getParameter("doctorId")).thenReturn(null);

        // Act and Assert
        assertThrows(Exception.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_InvalidDoctorId() throws Exception {
        // Arrange
        when(request.getParameter("doctorId")).thenReturn("abc");

        // Act and Assert
        assertThrows(Exception.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_DBConnectionFailure() throws Exception {
        // Arrange
        when(DBConnection.getConn()).thenThrow(new Exception("DB Connection failed"));

        // Act and Assert
        assertThrows(Exception.class, () -> servlet.doPost(request, response));
    }
}