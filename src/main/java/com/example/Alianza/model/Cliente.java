package com.example.Alianza.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    private String sharedKey;
    private String businessId;
    private String email;
    private String phone;
    private LocalDate dateAdded;
}
