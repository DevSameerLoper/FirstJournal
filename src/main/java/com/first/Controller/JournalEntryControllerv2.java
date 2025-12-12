package com.first.Controller;


import com.first.entity.JournalEntry;
import com.first.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")

public class JournalEntryControllerv2 {

    @Autowired
    private JournalEntryService journalEntryService;

    //get data
    @GetMapping
    public ResponseEntity<? > getList() {

        List<JournalEntry> entry = journalEntryService.getEntry();
        if (entry != null && !entry.isEmpty()){
            return new ResponseEntity<>(entry,HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    //create data
    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry journalEntry) {
        try {
            journalEntryService.saveEntry(journalEntry);
            return new ResponseEntity<>(journalEntry,HttpStatus.CREATED);
        }catch (Exception exception){
            return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }




    }

    //data get by id
    @GetMapping("id/{myid}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId myid) {
        Optional<JournalEntry> journalEntryN = journalEntryService.getById(myid);
        if (journalEntryN.isPresent()) {
            return new ResponseEntity<>(journalEntryN.get(), HttpStatus.OK);
        }else {
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }


    //delete mapping by id
    @DeleteMapping("id/{myid}")
    public ResponseEntity<?> deleteById(@PathVariable ObjectId myid) {
        journalEntryService.deleteById(myid);
      return new ResponseEntity<>(HttpStatus.OK)  ;
    }

    //update data
    @PutMapping("id/{myid}")
    public ResponseEntity<?> updateEntry(@PathVariable ObjectId myid, @RequestBody JournalEntry newJournalEntry) {
        JournalEntry old = journalEntryService.getById(myid).orElse(null);
        if (old != null) {
            old.setTitle(newJournalEntry.getTitle() != null && !newJournalEntry.getTitle().equals("") ? newJournalEntry.getTitle() : old.getTitle());
            old.setContent(newJournalEntry.getContent()!=null && !newJournalEntry.getContent().equals("")?newJournalEntry.getContent():old.getContent());
            journalEntryService.saveEntry(old);
            return  new ResponseEntity<>(old,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    }
}
