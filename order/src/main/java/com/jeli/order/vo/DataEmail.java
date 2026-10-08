package com.jeli.order.vo;

public class DataEmail {
    private Long orderId;
    private String tanggal;
    private String namaPelanggan;
    private String emailPelanggan;
    private String namaProduk;
    private Integer jumlah;
    private Double total;

    public DataEmail() {}

    public DataEmail(Long orderId, String tanggal, String namaPelanggan, String emailPelanggan, String namaProduk, Integer jumlah, Double total) {
        this.orderId = orderId;
        this.tanggal = tanggal;
        this.namaPelanggan = namaPelanggan;
        this.emailPelanggan = emailPelanggan;
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.total = total;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }
    public String getEmailPelanggan() { return emailPelanggan; }
    public void setEmailPelanggan(String emailPelanggan) { this.emailPelanggan = emailPelanggan; }
    public String getNamaProduk() { return namaProduk; }
    public void setNamaProduk(String namaProduk) { this.namaProduk = namaProduk; }
    public Integer getJumlah() { return jumlah; }
    public void setJumlah(Integer jumlah) { this.jumlah = jumlah; }
    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}
