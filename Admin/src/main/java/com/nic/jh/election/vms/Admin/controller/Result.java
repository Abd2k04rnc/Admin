package com.nic.jh.election.vms.Admin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/admin")
public class Result {
    @GetMapping("/info")
    String info(){
        return "Admin Service";
    }
}
