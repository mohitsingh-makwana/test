package com.Test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Test.dto.RequestDto;
import com.Test.dto.ResponseDto;
import com.Test.service.MainService;

@RestController

public class MainController {

    @Autowired
    private MainService mainService;

    @PostMapping("/bfhl")
    public ResponseEntity<ResponseDto> processData(
            @RequestBody RequestDto requestDto) {

        ResponseDto response = mainService.processData(requestDto);

        return ResponseEntity.ok(response);
    }
}