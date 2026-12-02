package studentmanager.repository;

import studentmanager.entity.StudentClasseSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface StudentClasseSectionRepository extends JpaRepository<StudentClasseSection, UUID> {
    List<StudentClasseSection> findByDeletedAtIsNull();
    List<StudentClasseSection> findByStudentClasseIdAndDeletedAtIsNull(UUID studentClasseId);
    List<StudentClasseSection> findByStudentIdAndDeletedAtIsNull(UUID studentId);
    List<StudentClasseSection> findByStatusAndDeletedAtIsNull(String status);
    List<StudentClasseSection> findByIsActiveTrueAndDeletedAtIsNull();
}