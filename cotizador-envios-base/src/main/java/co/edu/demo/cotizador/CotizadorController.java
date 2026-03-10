package co.edu.demo.cotizador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CotizadorController {

  @GetMapping("/")
  public String form() {
    return "index";
  }

  @PostMapping("/cotizar")
  public String cotizar(
      @RequestParam String origen,
      @RequestParam String destino,
      @RequestParam double pesoKg,
      @RequestParam String empresa,
      @RequestParam(defaultValue = "NORMAL") String prioridad,
      @RequestParam(defaultValue = "false") boolean seguro,
      Model model
  ) {
    // A PROPÓSITO: lógica en controlador, sin clases de dominio ni servicio.
    double base = 8000;                 // COP
    double porPeso = 2500 * pesoKg;     // COP
    double recargo = "EXPRESS".equalsIgnoreCase(prioridad) ? 6000 : 0;
    double valorSeguro = seguro ? 5000 : 0;

    Cotizacion c = new Cotizacion();
    c.setEmpresa(empresa);
    c.setOrigen(origen);
    c.setDestino(destino);
    c.setPesoKg(pesoKg);
    c.setPrioridad(prioridad);
    c.setSeguro(seguro);
    c.base = base;
    c.porPeso = porPeso;
    c.recargo = recargo;
    c.valorSeguro = valorSeguro;
    c.total = base + porPeso + recargo + valorSeguro;
    


    model.addAttribute("cotizacion", c);
    return "resultado";
  }
}
