/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alodiga.rfidscanner.service.dto;

import com.alodiga.rfidscanner.domain.enumeration.HealthDevice;

/**
 *
 * @author redsavarin
 */
public class RegisterDevice {

    private String client;

    private String serial;

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    @Override
    public String toString() {
        return "RegisterDevice{" + "client=" + client + ", serial=" + serial + '}';
    }
}
