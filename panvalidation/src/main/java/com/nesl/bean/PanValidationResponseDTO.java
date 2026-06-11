package com.nesl.bean;


import java.util.List;

import lombok.Data;

@Data
public class PanValidationResponseDTO {

    private String response_Code;

    private List<PanOutputData> outputData;
}