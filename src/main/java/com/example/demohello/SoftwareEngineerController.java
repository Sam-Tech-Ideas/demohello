package com.example.demohello;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    @Autowired
    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
         return softwareEngineerService.getAllSoftwareEngineers();
        //return List.of(
        //     new SoftwareEngineer(1, "Alice", "Java"),
        //     new SoftwareEngineer(2, "Bob", "Python, Django, Flask"),
        //     new SoftwareEngineer(3, "Charlie", "JavaScript, React, Node.js")

        // );
    }   

    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById(@PathVariable Integer id) {
         return softwareEngineerService.getSoftwareEngineerById(id);
        //return List.of(
        //     new SoftwareEngineer(1, "Alice", "Java"),
        //     new SoftwareEngineer(2, "Bob", "Python, Django, Flask"),
        //     new SoftwareEngineer(3, "Charlie", "JavaScript, React, Node.js")

        // );
    }   

    @PostMapping
    public void addNewSoftwareEngineer(
        @RequestBody
        SoftwareEngineer softwareEngineer) {
        softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
    }


   
}
