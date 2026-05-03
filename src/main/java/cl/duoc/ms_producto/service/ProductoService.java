package cl.duoc.ms_producto.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.duoc.ms_producto.model.Producto;
import cl.duoc.ms_producto.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository repo;

    public List<Producto> listarProductos(){
        return repo.findAll();
    }

    public Producto guardarProducto(Producto producto){
        return repo.save(producto);
    }

    public Optional<Producto>buscarPorId(Long id){
        return repo.findById(id);
    }

    public boolean eliminarProducto(long id){
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Producto> actualizarProducto(Long id, Producto productoNuevo){
        if (repo.existsById(id)) {
            productoNuevo.setId(id);
            return Optional.of(repo.save(productoNuevo));
        }
        return Optional.empty();
    }
    
}
