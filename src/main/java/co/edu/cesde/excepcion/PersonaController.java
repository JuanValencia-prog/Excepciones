package co.edu.cesde.excepcion;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class PersonaController {
    private final ValidacionService validacionService = new ValidacionService();

    @GetMapping("/validar-edad")
    public String validarEdad(@RequestParam int edad) {
        validacionService.validarEdadConExcepcionPersonalizada(edad);
        return "Edad " + edad + " es valida ";
    }

    @GetMapping("/validar-nombre")
    public String validarNombre(@RequestParam(required = false) String nombre) {
        validacionService.validarNombre(nombre);
        return "Nombre  " + nombre + " es valido ";
    }
}