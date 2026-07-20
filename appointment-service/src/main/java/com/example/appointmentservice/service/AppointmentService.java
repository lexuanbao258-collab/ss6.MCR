package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.AppointmentRequest;
import com.example.appointmentservice.entity.Appointment;
import com.example.appointmentservice.repository.AppointmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final RestTemplate restTemplate;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            RestTemplate restTemplate
    ) {
        this.appointmentRepository = appointmentRepository;
        this.restTemplate = restTemplate;
    }

    public Appointment createAppointment(AppointmentRequest request) {
        checkPatientExists(request.getPatientId());
        checkDoctorExists(request.getDoctorId());

        Appointment appointment = new Appointment();
        appointment.setPatientId(request.getPatientId());
        appointment.setDoctorId(request.getDoctorId());
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setReason(request.getReason());
        appointment.setStatus("PENDING");

        return appointmentRepository.save(appointment);
    }

    private void checkPatientExists(Long patientId) {
        try {
            restTemplate.getForEntity(
                    "http://patient-service/api/v1/patients/{id}",
                    Object.class,
                    patientId
            );
        } catch (HttpClientErrorException.NotFound exception) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Không tìm thấy bệnh nhân có id: " + patientId
            );
        } catch (RestClientException exception) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Không thể kết nối đến Patient Service"
            );
        }
    }

    private void checkDoctorExists(Long doctorId) {
        try {
            restTemplate.getForEntity(
                    "http://doctor-service/api/v1/doctors/{id}",
                    Object.class,
                    doctorId
            );
        } catch (HttpClientErrorException.NotFound exception) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Không tìm thấy bác sĩ có id: " + doctorId
            );
        } catch (RestClientException exception) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Không thể kết nối đến Doctor Service"
            );
        }
    }
}
