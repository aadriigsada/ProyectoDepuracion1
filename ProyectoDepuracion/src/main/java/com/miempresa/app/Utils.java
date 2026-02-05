package com.miempresa.app;

public class Utils {

    // Convierte a mayúsculas de forma segura
    public String convertirMayusculas(String texto) {
        if (texto == null) {
            return ""; // Devuelve cadena vacía si es null
        }
        return texto.toUpperCase();
    }
}
