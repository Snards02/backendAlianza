package com.example.Alianza.controller;

import com.example.Alianza.model.Cliente;
import com.example.Alianza.service.ClienteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:4200")
public class ClienteController {

    private static final Logger logger = LoggerFactory.getLogger(ClienteController.class);

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        logger.info("Listando todos los clientes");
        return clienteService.listarClientes();
    }

    @GetMapping("/search")
    public List<Cliente> buscarCliente(@RequestParam String sharedKey) {
        logger.info("Buscando cliente con sharedKey: {}", sharedKey);
        return clienteService.buscarPorSharedKey(sharedKey);
    }

    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        logger.info("Creando nuevo cliente: {}", cliente);
        return clienteService.crearCliente(cliente);
    }

    @GetMapping("/clientes/buscar-avanzado")
    public List<Cliente> buscarAvanzado(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String dateFrom,
            @RequestParam(required = false) String dateTo) {

        return clienteService.buscarAvanzado(email, phone, dateFrom, dateTo);

    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportarClientesCsv() {
        String csvContent = clienteService.generarCsvClientes();

        byte[] csvBytes = csvContent.getBytes(StandardCharsets.UTF_8);

        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=clientes.csv");
        headers.set(HttpHeaders.CONTENT_TYPE, "text/csv; charset=UTF-8");

        return new ResponseEntity<>(csvBytes, headers, HttpStatus.OK);
    }


}
