package com.nesl.bean;

import javax.validation.constraints.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class PanInputData {

    @NotBlank
    @Pattern(
      regexp="[A-Z]{5}[0-9]{4}[A-Z]{1}"
    )
    @JsonProperty("pan")
    private String pan;

    @NotBlank
    @Size(max = 85)
    @JsonProperty("name")
    private String name;

    @Size(max = 75)
    @JsonProperty("fathername")
    private String fathername;

    @NotBlank
    @Pattern(
      regexp="^(\\d{4}-\\d{2}-\\d{2}|\\d{2}/\\d{2}/\\d{4})$"
    )
    @JsonProperty("dob")
    private String dob;
}
