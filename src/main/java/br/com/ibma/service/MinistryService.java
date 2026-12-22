package br.com.ibma.service;

import br.com.ibma.model.Ministry;
import br.com.ibma.repository.MinistryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MinistryService {

    private final MinistryRepository ministryRepository;

    @Transactional(readOnly = true)
    public List<Ministry> findAll() {
        return ministryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Ministry> findById(Long id) {
        return ministryRepository.findById(id);
    }

    @Transactional
    public Ministry save(Ministry ministry) {
        return ministryRepository.save(ministry);
    }

    @Transactional
    public Ministry update(Long id, Ministry ministryDetails) {
        Ministry ministry = ministryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ministry not found"));

        ministry.setTitle(ministryDetails.getTitle());
        ministry.setDescription(ministryDetails.getDescription());
        ministry.setLeader(ministryDetails.getLeader());
        ministry.setSchedule(ministryDetails.getSchedule());
        ministry.setContact(ministryDetails.getContact());
        ministry.setImage(ministryDetails.getImage());

        return ministryRepository.save(ministry);
    }

    @Transactional
    public void delete(Long id) {
        ministryRepository.deleteById(id);
    }
}
