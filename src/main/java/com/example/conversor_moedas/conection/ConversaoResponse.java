package com.example.conversor_moedas.conection;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ConversaoResponse(
        String result,
        String base_code,
        String target_code,
        double conversion_rate,
        double conversion_result
) { }