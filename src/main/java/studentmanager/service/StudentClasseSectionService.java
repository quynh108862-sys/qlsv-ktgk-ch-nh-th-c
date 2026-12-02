package studentmanager.service;

import studentmanager.dto.StudentClasseSectionRequest;
import studentmanager.entity.StudentClasseSection;

import java.util.List;
import java.util.UUID;

public interface StudentClasseSectionService {
    List<StudentClasseSection> getAll();
    StudentClasseSection getById(UUID id);
    List<StudentClasseSection> getByClasseId(UUID classeId);
    List<StudentClasseSection> getByStudentId(UUID studentId);
    List<StudentClasseSection> getByStatus(String status);
    List<StudentClasseSection> getActive();
    StudentClasseSection create(StudentClasseSectionRequest request);
    List<StudentClasseSection> createBatch(List<StudentClasseSectionRequest> requests);
    StudentClasseSection update(UUID id, StudentClasseSectionRequest request);
    StudentClasseSection toggleActive(UUID id);
    StudentClasseSection changeClass(UUID id, UUID newClasseId, UUID userId);
    void softDelete(UUID id, UUID userId);
    StudentClasseSection restore(UUID id);
    void hardDelete(UUID id);
}