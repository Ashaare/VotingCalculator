package org.example1.votingcalc.controller;

import org.example1.votingcalc.entity.VEntity;
import org.example1.votingcalc.service.VService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VController {
    @Autowired
    private VService ser;
    @PostMapping("/add")
    public VEntity add(@RequestBody VEntity v){
        return ser.storeData(v);
    }

}
