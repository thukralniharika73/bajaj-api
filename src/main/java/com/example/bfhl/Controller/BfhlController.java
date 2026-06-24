package com.example.bfhl.Controller;

import com.example.bfhl.DTO.RequestDTO;
import com.example.bfhl.DTO.ResponseDTO;
import com.example.bfhl.Service.BfhlService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;

    @PostMapping
    public ResponseDTO process(@RequestBody RequestDTO request) {

        return bfhlService.processData(request);
    }
}
