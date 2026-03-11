package com.tienda.demo.repository;

import com.tienda.demo.domain.Categoria;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByActivoTrueAndDescripcionContainingIgnoreCase(String textoDescripcion);


    @Query("""
        SELECT c
        FROM Categoria c
        JOIN c.productos p
        WHERE c.activo = true
        AND p.activo = true
        AND LOWER(c.descripcion) LIKE LOWER(CONCAT('%',:texto,'%'))
        GROUP BY c
        HAVING COUNT(p) >= :cantidadMin
        ORDER BY COUNT(p) DESC
    """)
    List<Categoria> consultaJPQL(
            @Param("cantidadMin") int cantidadMin,
            @Param("texto") String texto
    );


    @Query(value = """
        SELECT c.*
        FROM categoria c
        JOIN producto p ON p.id_categoria = c.id_categoria
        WHERE c.activo = 1
        AND p.activo = 1
        AND c.descripcion LIKE CONCAT('%',:texto,'%')
        GROUP BY c.id_categoria
        HAVING COUNT(p.id_producto) >= :cantidadMin
        ORDER BY COUNT(p.id_producto) DESC
    """, nativeQuery = true)
    List<Categoria> consultaSQL(
            @Param("cantidadMin") int cantidadMin,
            @Param("texto") String texto
    );

}