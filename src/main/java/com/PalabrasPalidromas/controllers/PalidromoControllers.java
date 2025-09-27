package com.PalabrasPalidromas.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para verificar Palidromos
 */
@RestController
public class PalidromoControllers {
    /**
     * EndPoint para verificar si una plabra el Palidromo
     * @param word Palabra a verificar
     * @return un mensaje indica si la palabra es Palidromo o no
     */
   @GetMapping("/ruta/{word}")
    public String Palidrome(@PathVariable String word) {
        if(isPalidrome(word)){
            return "La Palabra: "+" "+word+" "+"es Palidroma";
        }else{
            return "La Palabra: "+" "+word+" "+"NO es Palidroma";
        }
    }

    /**
     * método para verificar si una palabra es Palidromo
     * @param word palabra a verificar
     * @return true si la palabra el Palidromo de lo contrario false
     */
    private boolean isPalidrome(String word) {
        int length = word.length();
        for (int i = 0; i < length / 2; i++) {
            if (word.charAt(i) != word.charAt(length - i - 1)) {
                return false;
            }

        }
        return true;
    }
}

