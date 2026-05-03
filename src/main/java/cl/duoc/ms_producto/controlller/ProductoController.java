package cl.duoc.ms_producto.controlller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.ms_producto.model.Producto;
import cl.duoc.ms_producto.service.ProductoService;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService service;

    
    

}
