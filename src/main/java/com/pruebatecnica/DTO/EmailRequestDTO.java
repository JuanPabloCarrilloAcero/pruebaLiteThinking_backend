package com.pruebatecnica.DTO;

import lombok.Data;

import java.io.File;

@Data
public class EmailRequestDTO {
    private String to;
    private String emailBody;
    private File file;
    private String subject="Prueba técnica";
    private String from="jpcafn@outlook.com";
}
