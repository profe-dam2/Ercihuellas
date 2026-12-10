package damx.reportsapi.controllers;

import damx.reportsapi.services.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/reports")

public class ReportsController {

    @Autowired
    private ReportService reportService;

    /*
    *
    * REPORTS PARA ERCIHUELLAS
    *
    * */
    @GetMapping("/getReport")
    public ResponseEntity<byte[]> getEvents(){
        System.out.println("Obteniendo informe");
        try {
            Map<String, Object> parms = new HashMap<>(); // Aquí van los parámetros/filtros (si son necesarios)
            byte[] report = reportService.generarReport("Animales", parms); // Indicar nombre del archivo .jasper
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.add("Content-Disposition","inline; filename=report.pdf");
            return new ResponseEntity<>(report, headers, HttpStatus.OK);

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }

    @GetMapping("/animales_fechas/{fechadesde}/{fechahasta}/{}")
    public ResponseEntity<byte[]> animales_fechas(@PathVariable String fechadesde,
                                                  @PathVariable String fechahasta){
        System.out.println("Obteniendo informe entre fechas");
        try {
            Map<String, Object> parms = new HashMap<>(); // Aquí van los parámetros/filtros (si son necesarios)
            parms.put("fechadesde", Date.valueOf(fechadesde));
            parms.put("fechahasta", Date.valueOf(fechahasta));
            byte[] report = reportService.generarReport("AnimalesFechas", parms); // Indicar nombre del archivo .jasper
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.add("Content-Disposition","inline; filename=report.pdf");
            return new ResponseEntity<>(report, headers, HttpStatus.OK);

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }


    @GetMapping("/animales/{especie}")
    public ResponseEntity<byte[]> animales(@PathVariable String especie){
        System.out.println("Obteniendo informe de las especies de los animales");
        System.out.println(especie);
        try {
            Map<String, Object> parms = new HashMap<>(); // Aquí van los parámetros/filtros (si son necesarios)
            parms.put("especie", especie.toLowerCase());
            byte[] report = reportService.generarReport("AnimalesEspecie", parms); // Indicar nombre del archivo .jasper
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.add("Content-Disposition","inline; filename=report.pdf");
            return new ResponseEntity<>(report, headers, HttpStatus.OK);

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }

    @GetMapping("/animales_raza/{raza}")
    public ResponseEntity<byte[]> animales_raza(@PathVariable String raza){
        System.out.println("Obteniendo informe de las razas de los animales");
        System.out.println(raza);
        try {
            Map<String, Object> parms = new HashMap<>(); // Aquí van los parámetros/filtros (si son necesarios)
            parms.put("raza", raza);
            byte[] report = reportService.generarReport("AnimalesRazas", parms); // Indicar nombre del archivo .jasper
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.add("Content-Disposition","inline; filename=report.pdf");
            return new ResponseEntity<>(report, headers, HttpStatus.OK);

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }


    @GetMapping("/informe_animal/{idanimal}")
    public ResponseEntity<byte[]> informe_animal(@PathVariable String idanimal){
        System.out.println("Obteniendo informe de un animal por id");
        try {
            Map<String, Object> parms = new HashMap<>(); // Aquí van los parámetros/filtros (si son necesarios)
            int id_animal = Integer.valueOf(idanimal);
            parms.put("id_animal", id_animal);
            byte[] report = reportService.generarReport("AnimalInforme", parms); // Indicar nombre del archivo .jasper
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.add("Content-Disposition","inline; filename=report.pdf");
            return new ResponseEntity<>(report, headers, HttpStatus.OK);

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }

}
