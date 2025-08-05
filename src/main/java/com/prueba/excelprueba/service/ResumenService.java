package com.prueba.excelprueba.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.excelprueba.dto.ResumenItemDto;
import com.prueba.excelprueba.dto.ResumenRequestDto;
import com.prueba.excelprueba.dto.ResumenResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ResumenService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    // ¡CAMBIA ESTA URL POR LA REAL!
    private static final String API_URL = "https://c6c734d2-abff-4895-89da-b2e18976e230.mock.pstmn.io/Resumen";

    public List<ResumenItemDto> obtenerDatosResumen(String ase, String dat) throws Exception {
        // 1. Crear el objeto con los parámetros internos
        Map<String, String> parametrosInternos = new HashMap<>();
        parametrosInternos.put("ase", ase);
        parametrosInternos.put("dat", dat);

        // 2. Convertir esos parámetros a un string JSON
        String jsonParametros = objectMapper.writeValueAsString(parametrosInternos);

        // 3. Crear el cuerpo de la petición principal
        ResumenRequestDto apiRequest = new ResumenRequestDto("getintNeto", jsonParametros);

        // 4. Configurar cabeceras y llamar al servicio
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<ResumenRequestDto> requestEntity = new HttpEntity<>(apiRequest, headers);

        ResumenResponseDto apiResponse = restTemplate.postForObject(API_URL, requestEntity, ResumenResponseDto.class);

        // 5. Validar la respuesta y devolver los datos
        if (apiResponse != null && apiResponse.getCodigoRespuesta() == 0) {
            return apiResponse.getJsonRespuesta();
        } else {
            String errorMessage = (apiResponse != null) ? apiResponse.getMensaje() : "Respuesta nula del servicio";
            throw new RuntimeException("Error al obtener datos del servicio: " + errorMessage);
        }
    }
}