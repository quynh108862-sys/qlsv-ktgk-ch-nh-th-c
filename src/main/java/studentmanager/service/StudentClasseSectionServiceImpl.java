package studentmanager.service;

import studentmanager.dto.StudentClasseSectionRequest;
import studentmanager.entity.StudentClasseSection;
import studentmanager.repository.StudentClasseSectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class StudentClasseSectionServiceImpl implements StudentClasseSectionService {

    @Autowired
    private StudentClasseSectionRepository repository;

    @Override
    public List<StudentClasseSection> getAll() {
        return repository.findByDeletedAtIsNull();
    }

    @Override
    public StudentClasseSection getById(UUID id) {
        return repository.findById(id)
                .filter(item -> item.getDeletedAt() == null)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy dữ liệu"));
    }

    @Override
    public List<StudentClasseSection> getByClasseId(UUID classeId) {
        return repository.findByStudentClasseIdAndDeletedAtIsNull(classeId);
    }

    @Override
    public List<StudentClasseSection> getByStudentId(UUID studentId) {
        return repository.findByStudentIdAndDeletedAtIsNull(studentId);
    }

    @Override
    public List<StudentClasseSection> getByStatus(String status) {
        return repository.findByStatusAndDeletedAtIsNull(status);
    }

    @Override
    public List<StudentClasseSection> getActive() {
        return repository.findByIsActiveTrueAndDeletedAtIsNull();
    }

    @Override
    public StudentClasseSection create(StudentClasseSectionRequest request) {
        StudentClasseSection section = StudentClasseSection.builder()
                .studentId(request.getStudentId())
                .studentClasseId(request.getStudentClasseId())
                .status(request.getStatus() != null ? request.getStatus() : "studying")
                .note(request.getNote())
                .startDate(request.getStartDate() != null ? request.getStartDate() : LocalDateTime.now())
                .endDate(request.getEndDate())
                .createdBy(request.getUserId())
                .isActive(true)
                .build();
        return repository.save(section);
    }

    @Override
    public List<StudentClasseSection> createBatch(List<StudentClasseSectionRequest> requests) {
        List<StudentClasseSection> list = new ArrayList<>();
        for (StudentClasseSectionRequest req : requests) {
            list.add(create(req));
        }
        return list;
    }

    @Override
    public StudentClasseSection update(UUID id, StudentClasseSectionRequest request) {
        StudentClasseSection section = getById(id);
        section.setStudentId(request.getStudentId());
        section.setStudentClasseId(request.getStudentClasseId());
        section.setStatus(request.getStatus());
        section.setNote(request.getNote());
        section.setStartDate(request.getStartDate());
        section.setEndDate(request.getEndDate());
        section.setUpdatedBy(request.getUserId());
        return repository.save(section);
    }

    @Override
    public StudentClasseSection toggleActive(UUID id) {
        StudentClasseSection section = getById(id);
        section.setIsActive(section.getIsActive() == null ? true : !section.getIsActive());
        return repository.save(section);
    }

    @Override
    public StudentClasseSection changeClass(UUID id, UUID newClasseId, UUID userId) {
        StudentClasseSection oldSection = getById(id);
        oldSection.setEndDate(LocalDateTime.now());
        oldSection.setStatus("dropped");
        oldSection.setIsActive(false);
        oldSection.setUpdatedBy(userId);
        repository.save(oldSection);

        StudentClasseSection newSection = StudentClasseSection.builder()
                .studentId(oldSection.getStudentId())
                .studentClasseId(newClasseId)
                .status("studying")
                .note("Chuyển từ lớp cũ sang")
                .startDate(LocalDateTime.now())
                .createdBy(userId)
                .isActive(true)
                .build();
        return repository.save(newSection);
    }

    @Override
    public void softDelete(UUID id, UUID userId) {
        StudentClasseSection section = getById(id);
        section.setDeletedAt(LocalDateTime.now());
        section.setDeletedBy(userId);
        section.setIsActive(false);
        repository.save(section);
    }

    @Override
    public StudentClasseSection restore(UUID id) {
        StudentClasseSection section = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy dữ liệu"));
        section.setDeletedAt(null);
        section.setDeletedBy(null);
        section.setIsActive(true);
        return repository.save(section);
    }

    @Override
    public void hardDelete(UUID id) {
        repository.deleteById(id);
    }
}