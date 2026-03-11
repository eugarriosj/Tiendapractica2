package com.tienda.demo.repository;

import com.tienda.demo.domain.Producto;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByActivoTrueAndPrecioBetweenAndExistenciasGreaterThanAndCategoria_ActivoTrueAndCategoria_DescripcionContainingIgnoreCaseOrderByPrecioAsc(
            BigDecimal precioMin,
            BigDecimal precioMax,
            int existenciasMin,
            String descripcionCategoria
    );


    @Query("""
        SELECT p
        FROM Producto p
        JOIN p.categoria c
        WHERE p.activo = true
        AND p.precio BETWEEN :precioMin AND :precioMax
        AND p.existencias > :existenciasMin
        AND c.activo = true
        AND LOWER(c.descripcion) LIKE LOWER(CONCAT('%',:descripcionCategoria,'%'))
        ORDER BY p.precio ASC
    """)
    List<Producto> consultaJPQL(
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax,
            @Param("existenciasMin") int existenciasMin,
            @Param("descripcionCategoria") String descripcionCategoria
    );


    @Query(value = """
        SELECT p.*
        FROM producto p
        JOIN categoria c ON p.id_categoria = c.id_categoria
        WHERE p.activo = 1
        AND p.precio BETWEEN :precioMin AND :precioMax
        AND p.existencias > :existenciasMin
        AND c.activo = 1
        AND c.descripcion LIKE CONCAT('%',:descripcionCategoria,'%')
        ORDER BY p.precio ASC
    """, nativeQuery = true)
    List<Producto> consultaSQL(
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax,
            @Param("existenciasMin") int existenciasMin,
            @Param("descripcionCategoria") String descripcionCategoria
    );

}