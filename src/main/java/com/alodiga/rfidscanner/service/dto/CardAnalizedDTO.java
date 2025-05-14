/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alodiga.rfidscanner.service.dto;

/**
 *
 * @author redsavarin
 */
public class CardAnalizedDTO {

    private String sessionUUID;
    private String cardUID;
    private String cipher;

    public String getSessionUUID() {
        return sessionUUID;
    }

    public void setSessionUUID(String sessionUUID) {
        this.sessionUUID = sessionUUID;
    }

    public String getCardUID() {
        return cardUID;
    }

    public void setCardUID(String cardUID) {
        this.cardUID = cardUID;
    }

    public String getCipher() {
        return cipher;
    }

    public void setCipher(String cipher) {
        this.cipher = cipher;
    }

    @Override
    public String toString() {
        return "CardAnalizedDTO{" + "sessionUUID=" + sessionUUID + ", cardUID=" + cardUID + ", cipher=" + cipher + '}';
    }
}
