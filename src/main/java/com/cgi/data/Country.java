package com.cgi.data;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class Country {
    String name;

    BigDecimal area;

    BigDecimal inhabitants;

    String capitalCity;

    int neighbours;
}
