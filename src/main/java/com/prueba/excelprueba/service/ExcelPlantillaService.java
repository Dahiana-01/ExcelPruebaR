package com.prueba.excelprueba.service;

import com.prueba.excelprueba.dto.ResumenItemDto;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExcelPlantillaService {

    // El nombre de tu plantilla
    private static final String TEMPLATE_PATH = "plantillas/Deta_jun_2023_31247741.xlsx";

    public byte[] generarExcelDesdePlantilla(List<ResumenItemDto> datos) throws Exception {
        if (datos == null || datos.isEmpty()) {
            throw new IllegalArgumentException("La lista de datos no puede estar vacía para generar el reporte.");
        }

        // Usamos el primer elemento para los datos generales del reporte
        ResumenItemDto data = datos.get(0);

        // Cargar la plantilla desde la carpeta 'resources/plantillas'
        InputStream templateInputStream = new ClassPathResource(TEMPLATE_PATH).getInputStream();

        try (Workbook workbook = new XSSFWorkbook(templateInputStream);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.getSheetAt(0);

            // Mapa de placeholders a valores reales
            Map<String, String> replacements = new HashMap<>();
            replacements.put("{{QCIFIN}}", String.valueOf(data.getQcifin()));
            replacements.put("{{SUARIO}}", "NOMBRE_A_DEFINIR");
            replacements.put("{{CODIGO_ASESOR}}", data.getCodigoAsesor().trim());
            replacements.put("{{TIPO_DE_NOVEDAD}}", "TIPO_A_DEFINIR");

            // Tabla Comisiones
            replacements.put("{{VALOR_BASE_LIQ}}", String.valueOf(data.getNetoComisionesSalariales()));
            replacements.put("{{VALOR_COMISION}}", String.valueOf(data.getValorComision()));
            replacements.put("{{SALDO_ANTERIOR}}", String.valueOf(data.getSaldoAnterior()));
            replacements.put("{{VALOR_A_DESCONTAR}}", String.valueOf(data.getValorADescontar()));
            replacements.put("{{NUEVO_SALDO}}", String.valueOf(data.getNuevoSaldo()));
            replacements.put("{{NETO_COMISIONES_SALARIALES}}", String.valueOf(data.getNetoComisionesSalariales()));

            // Tabla Bonificaciones
            replacements.put("{{VALOR_LIQUIDADO}}", "0.0"); // Valor por defecto

            // Itera sobre las celdas y reemplaza los valores
            for (Row row : sheet) {
                for (Cell cell : row) {
                    if (cell.getCellType() == CellType.STRING) {
                        String cellValue = cell.getStringCellValue();
                        for (Map.Entry<String, String> entry : replacements.entrySet()) {
                            if (cellValue.contains(entry.getKey())) {
                                cellValue = cellValue.replace(entry.getKey(), entry.getValue());
                            }
                        }
                        cell.setCellValue(cellValue);
                    }
                }
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }
}