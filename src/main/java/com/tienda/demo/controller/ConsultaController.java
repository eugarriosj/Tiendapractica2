package com.tienda.demo.controller;

import com.tienda.demo.repository.ProductoRepository;
import com.tienda.demo.repository.CategoriaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
public class ConsultaController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;


    // =============================
    // PAGINAS
    // =============================

    @GetMapping("/productos")
    public String productos() {
        return "productos";
    }

    @GetMapping("/categorias")
    public String categorias() {
        return "categorias";
    }


    // =============================
    // PRODUCTOS
    // =============================

    // 1 DERIVADA
    @GetMapping("/buscarProductosDerivada")
    public String buscarProductosDerivada(
            @RequestParam BigDecimal precioMin,
            @RequestParam BigDecimal precioMax,
            @RequestParam int existenciasMin,
            @RequestParam String descripcionCategoria,
            Model model) {

        var lista = productoRepository
                .findByActivoTrueAndPrecioBetweenAndExistenciasGreaterThanAndCategoria_ActivoTrueAndCategoria_DescripcionContainingIgnoreCaseOrderByPrecioAsc(
                        precioMin, precioMax, existenciasMin, descripcionCategoria);

        model.addAttribute("productos", lista);

        return "productos";
    }


    // 2 JPQL
    @GetMapping("/buscarProductosJPQL")
    public String buscarProductosJPQL(
            @RequestParam BigDecimal precioMin,
            @RequestParam BigDecimal precioMax,
            @RequestParam int existenciasMin,
            @RequestParam String descripcionCategoria,
            Model model) {

        var lista = productoRepository.consultaJPQL(
                precioMin, precioMax, existenciasMin, descripcionCategoria);

        model.addAttribute("productos", lista);

        return "productos";
    }


    // 3 SQL NATIVO
    @GetMapping("/buscarProductosSQL")
    public String buscarProductosSQL(
            @RequestParam BigDecimal precioMin,
            @RequestParam BigDecimal precioMax,
            @RequestParam int existenciasMin,
            @RequestParam String descripcionCategoria,
            Model model) {

        var lista = productoRepository.consultaSQL(
                precioMin, precioMax, existenciasMin, descripcionCategoria);

        model.addAttribute("productos", lista);

        return "productos";
    }



    @GetMapping("/buscarCategoriasDerivada")
    public String buscarCategoriasDerivada(
            @RequestParam String textoDescripcion,
            Model model) {

        var lista = categoriaRepository
                .findByActivoTrueAndDescripcionContainingIgnoreCase(textoDescripcion);

        model.addAttribute("categorias", lista);

        return "categorias";
    }


    @GetMapping("/buscarCategoriasJPQL")
    public String buscarCategoriasJPQL(
            @RequestParam int cantidadMinProductos,
            @RequestParam String textoDescripcion,
            Model model) {

        var lista = categoriaRepository
                .consultaJPQL(cantidadMinProductos, textoDescripcion);

        model.addAttribute("categorias", lista);

        return "categorias";
    }


    @GetMapping("/buscarCategoriasSQL")
    public String buscarCategoriasSQL(
            @RequestParam int cantidadMinProductos,
            @RequestParam String textoDescripcion,
            Model model) {

        var lista = categoriaRepository
                .consultaSQL(cantidadMinProductos, textoDescripcion);

        model.addAttribute("categorias", lista);

        return "categorias";
    }

}