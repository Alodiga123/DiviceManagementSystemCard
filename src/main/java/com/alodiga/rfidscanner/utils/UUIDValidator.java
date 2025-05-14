/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alodiga.rfidscanner.utils;

/**
 *
 * @author redsavarin
 */
import java.util.UUID;

public class UUIDValidator {

    public static boolean isValidUUID(String uuidString) {
        try {
            UUID.fromString(uuidString);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        String uuidToValidate = "123e4567-e89b-12d3-a456-426655440000";

        if (isValidUUID(uuidToValidate)) {
            System.out.println("El string '" + uuidToValidate + "' es un UUID válido.");
        } else {
            System.out.println("El string '" + uuidToValidate + "' no es un UUID válido.");
        }
    }
}
