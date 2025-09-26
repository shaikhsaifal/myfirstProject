package E.digest.myfirstProject.controller;

import E.digest.myfirstProject.entity.JournalEntry;
import E.digest.myfirstProject.entity.User;
import E.digest.myfirstProject.service.JournalEntryService;
import E.digest.myfirstProject.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private UserService userService;

    @Autowired
    private JournalEntryService journalentryservice; // make sure you use this exact name

    // ✅ Get all entries
    @GetMapping("/{userName}")
    public List<JournalEntry> getAllEntriesOfUser(@PathVariable String userName) {
        User user =userService.findByUserName(userName);
        if (user !=null){
            return user.getJournalentries();
        }
        return null;
    }

    // ✅ Create new entry
    @PostMapping("/{userName}")
    public JournalEntry createEntry(@RequestBody JournalEntry myEntry,@PathVariable String userName) {
        User user =userService.findByUserName(userName);
        if (user ==null){
            throw new RuntimeException("User not found"+userName);
        }
        myEntry.setDate(LocalDateTime.now());
        JournalEntry saved =journalentryservice.saveEntry(myEntry);
        //Link journal Entry with user
        user.getJournalentries().add(saved);
        userService.saveEntry(user);
        return saved;
    }

    // ✅ Get entry by ID
    @GetMapping("/id/{id}")
    public Optional<JournalEntry> getJournalEntryById(@PathVariable String id) {
        return journalentryservice.findById(id);
    }

    // ✅ Delete entry by ID, delete and put are remaining to complete
    @DeleteMapping("/id/{id}")
    public void deleteById(@PathVariable String id) {
        journalentryservice.deleteById(id);
    }

    // ✅ Update entry by ID
    @PutMapping("/id/{id}")
    public JournalEntry updateEntry(@PathVariable String id, @RequestBody JournalEntry updatedEntry) {
        Optional<JournalEntry> optionalEntry = journalentryservice.findById(id);
        if (optionalEntry.isPresent()) {
            JournalEntry existingEntry = optionalEntry.get();
            existingEntry.setTitle(updatedEntry.getTitle());
            existingEntry.setContent(updatedEntry.getContent());
            existingEntry.setDate(LocalDateTime.now());
            return journalentryservice.saveEntry(existingEntry);
        } else {
            return null; // or throw ResponseStatusException(HttpStatus.NOT_FOUND)
        }
    }
}
