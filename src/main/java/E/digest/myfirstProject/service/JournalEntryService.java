package E.digest.myfirstProject.service;

import E.digest.myfirstProject.entity.JournalEntry;
import E.digest.myfirstProject.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// controller --> service --> repository --> entity
@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    // Save or update entry
    public JournalEntry saveEntry(JournalEntry journalEntry) {
        return journalEntryRepository.save(journalEntry);
    }

    // Get all entries
    public List<JournalEntry> getAll() {
        return journalEntryRepository.findAll();
    }

    // Find entry by ID (ObjectId)
    public Optional<JournalEntry> findById(String id) {
        return journalEntryRepository.findById(id);
    }

//     Delete entry by ID (ObjectId)
    public JournalEntry deleteById(String id) {
        journalEntryRepository.deleteById(id);
        return null;
    }
}
