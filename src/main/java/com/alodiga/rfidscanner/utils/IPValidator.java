/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alodiga.rfidscanner.utils;

/**
 *
 * @author redsavarin
 */

public class IPValidator {

    public static boolean isValidIPv4(String ip) {
        String[] groups = ip.split("\\.");
        if (groups.length != 4) {
            return false;
        }

        for (String group : groups) {
            try {
                int number = Integer.parseInt(group);
                if (number < 0 || number > 255 || (group.length() > 1 && group.startsWith("0"))) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String ip = "192.168.0.1";
        if (isValidIPv4(ip)) {
            System.out.println("La IP " + ip + " es válida.");
        } else {
            System.out.println("La IP " + ip + " no es válida.");
        }
    }
}
