package com.jeli.order.vo;

public class Pelanggan {
    private Long id;
    private String kode;
    private String nama;
    private String alamat;
    private String email;

    public Pelanggan() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
