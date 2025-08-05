package com.prueba.excelprueba.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.excelprueba.dto.ResumenItemDto;
import com.prueba.excelprueba.service.ExcelPlantillaService;
import com.prueba.excelprueba.service.ResumenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/plantillas") // El prefijo para todas las rutas de este controlador.
public class PlantillaController {

    /**
     * Inyección de dependencias. Spring se encarga de crear e inyectar
     * una instancia de nuestros servicios.
     */
    @Autowired
    private ResumenService resumenService;

    @Autowired
    private ExcelPlantillaService excelPlantillaService;

    /**
     * Endpoint para generar y descargar el reporte Excel.
     * Se accede a través de una petición GET a /api/plantillas/generar
     *
     * @param ase El código del asesor, recibido como parámetro en la URL (ej: ?ase=1135).
     * @param dat La fecha del reporte, recibida como parámetro en la URL (ej: &dat=20230630).
     * @return Una respuesta HTTP que contiene el archivo Excel para su descarga.
     */
    @GetMapping("/generar")
    public ResponseEntity<byte[]> generarReporte(
            @RequestParam String ase,
            @RequestParam String dat) {

        try {
            // --- PASO 1: Obtener los datos ---
            // Llamamos al servicio que se encarga de la lógica de negocio para
            // consumir el API externo.
            System.out.println("Iniciando obtención de datos para asesor: " + ase + ", fecha: " + dat);
            List<ResumenItemDto> datos = resumenService.obtenerDatosResumen(ase, dat);
            System.out.println("Datos obtenidos correctamente. " + datos.size() + " registros encontrados.");

            // --- PASO 2: Generar el archivo Excel ---
            // Pasamos los datos obtenidos al servicio de Excel para que rellene la plantilla.
            // Este servicio nos devuelve el archivo como un array de bytes.
            System.out.println("Generando archivo Excel desde la plantilla...");
            byte[] excelEnBytes = excelPlantillaService.generarExcelDesdePlantilla(datos);
            System.out.println("Archivo Excel generado en memoria.");

            // --- PASO 3: Preparar la respuesta para la descarga ---
            // Creamos un nombre dinámico para el archivo que se va a descargar.
            String filename = "Reporte_Resumen_" + ase + "_" + dat + ".xlsx";

            // Configuramos las cabeceras HTTP. Esto es crucial para que el navegador
            // entienda que debe tratar la respuesta como un archivo para descargar.
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"");

            // Construimos y devolvemos la respuesta.
            // - .ok() establece el código de estado HTTP 200 (OK).
            // - .headers() añade las cabeceras que configuramos.
            // - .contentType() define el tipo de contenido (un flujo de datos binario).
            // - .body() contiene el archivo Excel en sí (el array de bytes).
            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(excelEnBytes);

        } catch (Exception e) {
            // --- MANEJO DE ERRORES ---
            // Si algo falla en cualquiera de los pasos anteriores, se captura la excepción.
            System.err.println("Error al generar el reporte: " + e.getMessage());
            e.printStackTrace();

            // Devolvemos una respuesta de error con código HTTP 500 (Internal Server Error)
            // y un mensaje descriptivo en el cuerpo.
            String mensajeError = "Error al generar el reporte: " + e.getMessage();
            return ResponseEntity
                    .status(500)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(mensajeError.getBytes());
        }
    }
}