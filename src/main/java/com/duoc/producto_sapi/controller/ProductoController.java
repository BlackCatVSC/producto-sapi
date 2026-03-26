package com.duoc.producto_sapi.controller;
import com.duoc.producto_sapi.model.Producto;
import com.duoc.producto_sapi.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<?> listarProductos(){
        try{
            List<Producto> productos = productoService.listar();
            return ResponseEntity.ok(productos);
        }catch (Exception e){
            return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar productos");
        }
    }

    @PostMapping
    public ResponseEntity<?> guadarProducto(@RequestBody Producto producto){
        try{
            if(producto.getId() == null || producto.getNombre() == null || producto.getPrecio() == null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Oye rellena todos los campos embarao.");
            }
            if (productoService.existePorId(producto.getId())){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Ya existe un producto con ese id");
            }
            Producto nuevoProducto = productoService.guardarProducto(producto);
            return  ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar el produto");
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProducto(@PathVariable Integer id, @RequestBody Producto producto){
        try{
            if(producto.getNombre() == null || producto.getPrecio() == null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Faltan datos para actualizar el producto");
            }
            if(!productoService.existePorId(producto.getId())){
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Producto no encontrado para actualizar");
            }
            producto.setId(id);
            Producto actualizado = productoService.guardarProducto(producto);
            return ResponseEntity.ok(actualizado);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al actualizar el producto");
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Integer id){
        try{
            if (!productoService.existePorId(id)){
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Producto no encontrado para eliminar");
            }
            productoService.eliminarProducto(id);
            return ResponseEntity.ok("Producto eliminado correctamente");
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar el producto");
        }
    }
}
