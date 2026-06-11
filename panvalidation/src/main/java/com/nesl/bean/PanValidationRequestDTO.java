package com.nesl.bean;

import java.util.List;

import lombok.Data;

@Data
public class PanValidationRequestDTO {

    private List<PanInputData> inputData;

    private String signature;
}