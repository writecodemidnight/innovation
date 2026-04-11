package com.campusclub.service;

import com.campusclub.dto.AlgorithmRequest;
import com.campusclub.dto.AlgorithmResponse;

public interface AlgorithmService {

    AlgorithmResponse executeWithRetry(AlgorithmRequest request);
}
