package com.agency.Enterprice.Enterprice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

// import jakarta.validation.constraints.Pattern;
import java.util.regex.Pattern;


//     // Validar email corporativo (ejemplo simple)
//     public static boolean isCorporateEmail(String email) {
//         return email != null && email.endsWith("@empresa.com");
//     }
// }

public class EnterpriceUtils {
    /**
     * Validates the RUC (Registro Único de Contribuyentes) format for Peru.
     * A valid RUC is 11 digits long:
     * @param ruc The RUC string to validate.
     * @return true if the RUC is valid, false otherwise.
     */
    public static boolean isValidRuc(String ruc) {
        if (ruc == null || ruc.length() != 11|| !ruc.matches("\\d{11}")){
            return false;
        }

        int[] weights = {5, 4, 3, 2, 7, 6, 5, 4, 3, 2};
        int sum = 0;

        // Se calcula la suma de los productos de los 10 primeros dígitos
        // con sus respectivos pesos.
        for (int i = 0; i < 10; i++) {
        int digit = Character.getNumericValue(ruc.charAt(i));
            sum += digit * weights[i];
        }

        int checkDigit = 11 - (sum % 11);

        // Ajustamos el dígito verificador según las reglas del algoritmo.
        if (checkDigit == 10) {
            checkDigit = 0;
        } else if (checkDigit == 11) {
            checkDigit = 0;
        }

        // Se compara el dígito verificador calculado con el último dígito del RUC.
        int lastRucDigit = Character.getNumericValue(ruc.charAt(10));
        
        return lastRucDigit == checkDigit;
    }
}