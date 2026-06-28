package com.labpc.model;

public class PC {

    private int id;
    private String kodePC;
    private StatusPC status;

    public PC() {}

    public PC(int id, String kodePC, StatusPC status) {
        this.id = id;
        this.kodePC = kodePC;
        this.status = status;
    }

    public PC(String kodePC, StatusPC status) {
        this.kodePC = kodePC;
        this.status = status;
    }

    

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getKodePC() { return kodePC; }
    public void setKodePC(String kodePC) { this.kodePC = kodePC; }

    public StatusPC getStatus() { return status; }
    public void setStatus(StatusPC status) { this.status = status; }

    @Override
    public String toString() {
        return kodePC + " [" + status + "]";
    }
}
