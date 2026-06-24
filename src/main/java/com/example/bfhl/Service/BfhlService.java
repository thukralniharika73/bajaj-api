package com.example.bfhl.Service;

import com.example.bfhl.DTO.RequestDTO;
import com.example.bfhl.DTO.ResponseDTO;

public interface BfhlService {

    ResponseDTO processData(RequestDTO request);
}