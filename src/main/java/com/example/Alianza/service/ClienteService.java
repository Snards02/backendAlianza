package com.example.Alianza.service;

import com.example.Alianza.model.Cliente;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final List<Cliente> clientes = new ArrayList<>();

    public ClienteService() {
        // Datos iniciales de prueba
        clientes.add(new Cliente("jsmith", "12345", "jsmith@email.com", "1234567890", LocalDate.now()));
        clientes.add(new Cliente("mjones", "67890", "mjones@email.com", "0987654321", LocalDate.now()));
        clientes.add(new Cliente("jgutierrez", "Juliana Gutierrez", "jgutierrez@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));
        clientes.add(new Cliente("mmartinez", "Manuel Martínez", "mmartinez@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));
        clientes.add(new Cliente("aruiz", "Ana Ruíz", "aruiz@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));
        clientes.add(new Cliente("ogarcia", "Oscar García", "ogarcia@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));
        clientes.add(new Cliente("tramos", "Tania Ramos", "tramos@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));
        clientes.add(new Cliente("cariza", "Carlos Ariza", "cariza@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));
        clientes.add(new Cliente("rvillaneda", "Rodrigo Villaneda", "rvillaneda@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));
        clientes.add(new Cliente("mfonseca", "Mauricio Fonseca", "mfonseca@gmail.com", "3219876543", LocalDate.of(2019, 5, 20)));

    }

    public List<Cliente> listarClientes() {
        return clientes;
    }

    public List<Cliente> buscarPorSharedKey(String sharedKey) {
        return clientes.stream()
                .filter(c -> c.getSharedKey().equalsIgnoreCase(sharedKey))
                .collect(Collectors.toList());
    }

    public Cliente crearCliente(Cliente cliente) {
        cliente.setDateAdded(LocalDate.now());
        clientes.add(cliente);
        return cliente;
    }

    public List<Cliente> buscarAvanzado(String email, String phone, String dateFrom, String dateTo) {
        return clientes.stream()
                .filter(c -> (email == null || c.getEmail().toLowerCase().contains(email.toLowerCase())))
                .filter(c -> (phone == null || c.getPhone().toLowerCase().contains(phone.toLowerCase())))
                .filter(c -> {
                    if (dateFrom == null && dateTo == null) return true;
                    try {
                        LocalDate fechaCliente = c.getDateAdded();
                        if (dateFrom != null && dateTo != null) {
                            LocalDate from = LocalDate.parse(dateFrom);
                            LocalDate to = LocalDate.parse(dateTo);
                            return ( !fechaCliente.isBefore(from) ) && ( !fechaCliente.isAfter(to) );
                        } else if (dateFrom != null) {
                            LocalDate from = LocalDate.parse(dateFrom);
                            return !fechaCliente.isBefore(from);
                        } else { // dateTo != null
                            LocalDate to = LocalDate.parse(dateTo);
                            return !fechaCliente.isAfter(to);
                        }
                    } catch (Exception e) {
                        return false;
                    }
                })
                .collect(Collectors.toList());
    }

    public String generarCsvClientes() {
        StringBuilder sb = new StringBuilder();
        sb.append("SharedKey,BusinessId,Email,Phone,DateAdded\n");

        for (Cliente c : clientes) {
            sb.append(c.getSharedKey()).append(",");
            sb.append(c.getBusinessId()).append(",");
            sb.append(c.getEmail()).append(",");
            sb.append(c.getPhone()).append(",");
            sb.append(c.getDateAdded()).append("\n");
        }
        return sb.toString();
    }


}
