package studentmanager.controller;

import studentmanager.dto.StudentClasseSectionRequest;
import studentmanager.entity.StudentClasseSection;
import studentmanager.service.StudentClasseSectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/student-classe-sections")
public class StudentClasseSectionController {

    @Autowired
    private StudentClasseSectionService service;

    // 1. Lấy tất cả bản ghi
    @GetMapping
    public ResponseEntity<List<StudentClasseSection>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // 2. Lấy chi tiết 1 bản ghi theo ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentClasseSection> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // 3. Lấy danh sách theo ID lớp học hành chính
    @GetMapping("/class/{classeId}")
    public ResponseEntity<List<StudentClasseSection>> getByClasseId(@PathVariable UUID classeId) {
        return ResponseEntity.ok(service.getByClasseId(classeId));
    }

    // 4. Lấy quá trình học của 1 sinh viên theo studentId
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<StudentClasseSection>> getByStudentId(@PathVariable UUID studentId) {
        return ResponseEntity.ok(service.getByStudentId(studentId));
    }

    // 5. Lọc danh sách theo trạng thái (studying, completed, dropped)
    @GetMapping("/status/{status}")
    public ResponseEntity<List<StudentClasseSection>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

    // 6. Lấy danh sách các bản ghi đang hoạt động (is_active = true)
    @GetMapping("/active")
    public ResponseEntity<List<StudentClasseSection>> getActive() {
        return ResponseEntity.ok(service.getActive());
    }

    // 7. Thêm mới sinh viên vào lớp
    @PostMapping
    public ResponseEntity<StudentClasseSection> create(@RequestBody StudentClasseSectionRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    // 8. Thêm hàng loạt sinh viên vào lớp
    @PostMapping("/batch")
    public ResponseEntity<List<StudentClasseSection>> createBatch(@RequestBody List<StudentClasseSectionRequest> requests) {
        return ResponseEntity.ok(service.createBatch(requests));
    }

    // 9. Cập nhật thông tin bản ghi
    @PutMapping("/{id}")
    public ResponseEntity<StudentClasseSection> update(@PathVariable UUID id, @RequestBody StudentClasseSectionRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    // 10. Đổi trạng thái kích hoạt (Bật / Tắt is_active)
    @PutMapping("/{id}/toggle-active")
    public ResponseEntity<StudentClasseSection> toggleActive(@PathVariable UUID id) {
        return ResponseEntity.ok(service.toggleActive(id));
    }

    // 11. Chuyển lớp cho sinh viên
    @PutMapping("/{id}/change-class")
    public ResponseEntity<StudentClasseSection> changeClass(
            @PathVariable UUID id, 
            @RequestParam UUID newClasseId, 
            @RequestParam(required = false) UUID userId) {
        return ResponseEntity.ok(service.changeClass(id, newClasseId, userId));
    }

    // 12. Xóa mềm (Soft Delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id, @RequestParam(required = false) UUID userId) {
        service.softDelete(id, userId);
        return ResponseEntity.ok("Xóa thành công");
    }

    // 13. Khôi phục bản ghi đã bị xóa mềm (Restore)
    @PutMapping("/{id}/restore")
    public ResponseEntity<StudentClasseSection> restore(@PathVariable UUID id) {
        return ResponseEntity.ok(service.restore(id));
    }

    // 14. Xóa vĩnh viễn khỏi Database (Hard Delete)
    @DeleteMapping("/{id}/hard-delete")
    public ResponseEntity<String> hardDelete(@PathVariable UUID id) {
        service.hardDelete(id);
        return ResponseEntity.ok("Đã xóa vĩnh viễn");
    }
}