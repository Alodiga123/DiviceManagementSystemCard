/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alodiga.rfidscanner.service.dto;

import java.time.Instant;
import java.util.UUID;

/**
 *
 * @author redsavarin
 */
public class ResponseSessionToken {

    private UUID sesionToken;
    private Instant activeTime;
    private Instant endTime;

    public UUID getSesionToken() {
        return sesionToken;
    }

    public void setSesionToken(UUID sesionToken) {
        this.sesionToken = sesionToken;
    }

    public Instant getActiveTime() {
        return activeTime;
    }

    public void setActiveTime(Instant activeTime) {
        this.activeTime = activeTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public void setEndTime(Instant endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "ResponseSessionToken{" + "sesionToken=" + sesionToken + ", activeTime=" + activeTime + ", endTime=" + endTime + '}';
    }
}
