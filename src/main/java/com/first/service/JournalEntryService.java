package com.first.service;

import com.first.entity.JournalEntry;
import com.first.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {
    private static final Logger log = LoggerFactory.getLogger(JournalEntryService.class);
    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public  void saveEntry(JournalEntry journalEntry){
        try {
            journalEntry.setDate(LocalDateTime.now());
            journalEntryRepository.save(journalEntry);
        }catch (Exception exception){
            log.error("Exception",exception);
        }

    }
    public List<JournalEntry> getEntry(){
       return journalEntryRepository.findAll();
    }
    //get by id
    public Optional<JournalEntry> getById(ObjectId myid){
        return  journalEntryRepository.findById(myid);
    }
    //delete by id
    public  void deleteById(ObjectId myid){

        journalEntryRepository.deleteById(myid);
    }
    //update data

}
//controller-->service-->repository