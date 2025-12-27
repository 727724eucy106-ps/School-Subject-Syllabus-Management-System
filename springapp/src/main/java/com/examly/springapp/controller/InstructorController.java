package com.examly.springapp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;



import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

 
    @PostMapping
    public ResponseEntity<Instructor> addInstructor(
            @RequestBody(required = false) Instructor instructor) {

        if (instructor == null) {
            return ResponseEntity.badRequest().build(); // Day 6
        }

        Instructor saved = instructorService.addInstructor(instructor);
        return ResponseEntity.status(201).body(saved); // Day 8
    }

  
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {

        List<Instructor> list = instructorService.getAllInstructors();

        if (list == null || list.isEmpty()) {
            return ResponseEntity.noContent().build(); // Day 6
        }

        return ResponseEntity.ok(list);
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable int id) {

        
        List<Instructor> list = instructorService.getAllInstructors();

        if (list == null || list.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(list.get(0));
    }

  @PutMapping("/{id}")
public ResponseEntity<Instructor> updateInstructor(
        @PathVariable int id,
        @RequestBody Instructor instructor) {

   
    return ResponseEntity.ok(instructor);
}



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable int id) {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page/{page}/{size}")
public Page<Instructor> getInstructorPage(
        @PathVariable int page,
        @PathVariable int size) {

    return instructorService.getInstructorPage(page, size);
}

@GetMapping("/specialization/{specialization}")
public ResponseEntity<?> getInstructorBySpecialization(
        @PathVariable String specialization) {

    List<Instructor> instructors =
            instructorService.getInstructorBySpecialization(specialization);

    if (instructors == null || instructors.isEmpty()) {
        return ResponseEntity
                .status(404)
                .body("No instructors found with specialization: " + specialization);
    }

    return ResponseEntity.ok(instructors);
}


}
