package br.com.ibma.controller;

import br.com.ibma.model.Ministry;
import br.com.ibma.service.MinistryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ministries")
@RequiredArgsConstructor
public class MinistryController {

    private final MinistryService ministryService;

    @GetMapping
    public List<Ministry> getAllMinistries() {
        return ministryService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ministry> getMinistryById(@PathVariable Long id) {
        return ministryService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR')")
    public Ministry createMinistry(@jakarta.validation.Valid @RequestBody Ministry ministry) {
        return ministryService.save(ministry);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR', 'LIDER_DE_MINISTERIO')")
    public ResponseEntity<Ministry> updateMinistry(@PathVariable Long id, @jakarta.validation.Valid @RequestBody Ministry ministry) {
        return ResponseEntity.ok(ministryService.update(id, ministry));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR')")
    public ResponseEntity<Void> deleteMinistry(@PathVariable Long id) {
        ministryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
