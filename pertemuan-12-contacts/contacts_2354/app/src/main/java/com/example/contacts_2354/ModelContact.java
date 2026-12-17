package com.example.contacts_2354;

public class ModelContact {
    private String nama;
    private String phone;

    public ModelContact(String nama, String phone) {
        this.nama = nama;
        this.phone = phone;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}


