//package E.digest.myfirstProject.controller;
//
//import E.digest.myfirstProject.entity.JournalEntry;
//import E.digest.myfirstProject.service.JournalEntryService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/1journal")
//public class JournalEntryController {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//    // GET all entries
//    @GetMapping
//    public ResponseEntity<List<JournalEntry>> getAll() {
//        List<JournalEntry> entries = journalEntryService.getAll();
//        return ResponseEntity.ok(entries);
//    }
//
//    // GET by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<JournalEntry> getById(@PathVariable Long id) {
//        Optional<JournalEntry> entry = journalEntryService.findById(id);
//        return entry.map(ResponseEntity::ok)
//                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
//    }
//
//    // POST new entry
//    @PostMapping
//    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry newEntry) {
//        newEntry.setDate(LocalDateTime.now());
//        journalEntryService.saveEntry(newEntry);
//        return ResponseEntity.status(HttpStatus.CREATED).body(newEntry);
//    }
//
//    // PUT update entry
//    @PutMapping("/{id}")
//    public ResponseEntity<JournalEntry> updateEntry(@PathVariable Long id,
//                                                    @RequestBody JournalEntry updatedEntry) {
//        Optional<JournalEntry> existingEntryOpt = journalEntryService.findById(id);
//        if (existingEntryOpt.isEmpty()) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//        }
//
//        JournalEntry existingEntry = existingEntryOpt.get();
//        existingEntry.setTitle(updatedEntry.getTitle());
//        existingEntry.setContent(updatedEntry.getContent());
//        existingEntry.setDate(LocalDateTime.now());
//        journalEntryService.saveEntry(existingEntry);
//
//        return ResponseEntity.ok(existingEntry);
//    }
//
//    // DELETE entry by ID
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteEntry(@PathVariable Long id) {
//        Optional<JournalEntry> existingEntry = journalEntryService.findById(id);
//        if (existingEntry.isEmpty()) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//        }
//
//        journalEntryService.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }
//}