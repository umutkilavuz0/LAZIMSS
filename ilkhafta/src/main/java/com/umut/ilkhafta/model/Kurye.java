package com.umut.ilkhafta.model;

public class Kurye {
    private int id;
    private String isim;
    private String durum;

    public Kurye() {} // POST için boş constructor ŞART!

    public Kurye(int id, String isim, String durum) {
        this.id = id;
        this.isim = isim;
        this.durum = durum;
    }

    // GETTER – SETTER
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIsim() { return isim; }
    public void setIsim(String isim) { this.isim = isim; }

    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }
}
