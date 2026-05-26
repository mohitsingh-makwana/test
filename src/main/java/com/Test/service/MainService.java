package com.Test.service;

import com.Test.dto.RequestDto;
import com.Test.dto.ResponseDto;

public interface MainService {

    ResponseDto processData(RequestDto requestDto);
}