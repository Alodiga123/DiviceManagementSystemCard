/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alodiga.rfidscanner.service.dto;

/**
 *
 * @author redsavarin
 */
public class ClientRegisterDTO {

    private String Client;

    public String getClient() {
        return Client;
    }

    public void setClient(String Client) {
        this.Client = Client;
    }

    @Override
    public String toString() {
        return "clientRegisterDTO{" + "Client=" + Client + '}';
    }
}
