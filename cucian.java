/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasalaundry;

import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO (diadaptasi oleh AI)
 */
public class cucian { 
    
    private String database = "pbo_2310010166"; 
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public String var_id_pelanggan, var_tanggal_masuk, var_tanggal_selesai = null;
    public boolean validasi = false;
    
    public cucian (){ 
        try {
            // Driver ini (v5) sudah BENAR untuk library mysql-connector-java-5.1.23-bin.jar
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Berhasil koneksi ke " + database);
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, " Terjadi error koneksi:\n"+e.getMessage());
        }
    }
    
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah=koneksiDB.createStatement();
            ResultSet ds=perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model=new DefaultTableModel();
            
            // Nama Kolom disesuaikan
            model.addColumn("ID Cucian");    
            model.addColumn("ID Pelanggan");
            model.addColumn("Tgl Masuk");
            model.addColumn("Tgl Selesai"); // Sesuai database
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            while (ds.next()){
                Object[] baris = new Object[kolom];
                for(int j = 1; j<= kolom; j++){
                    baris[j-1] = ds.getObject(j);
                
                }
                model.addRow(baris);
                tabel.setModel(model);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error load data: " + e.getMessage());
        }
    }
    
    // Versi Statement (STS) untuk Simpan Cucian
    // PERBAIKAN: Tipe data parameter ID diubah menjadi String
    public void simpanCucianSTS(String id_cucian, String id_pelanggan, String tgl_masuk, String tgl_selesai){
        try {
           // PERBAIKAN: Nama kolom database dan kutip (') untuk varchar
           String cekPrimary = "SELECT * FROM cucian WHERE ID_Cucian='"+id_cucian+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nID Pelanggan : "+data.getString("ID_Pelanggan")+
                            "\nTanggal Masuk :"+data.getString("Tgl_Masuk")+
                            "\nTanggal Selesai :"+data.getString("Tgl_Selesai"); // PERBAIKAN
               JOptionPane.showMessageDialog(null, "ID Cucian sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_id_pelanggan = data.getString("ID_Pelanggan"); 
               this.var_tanggal_masuk = data.getString("Tgl_Masuk"); 
               this.var_tanggal_selesai = data.getString("Tgl_Selesai"); 
           }
           else{
                // PERBAIKAN: Nama kolom database dan kutip (') untuk varchar
               String sql = "INSERT INTO cucian (ID_Cucian, ID_Pelanggan, Tgl_Masuk, Tgl_Selesai) VALUES"
                       + "('"+id_cucian+"', '"+id_pelanggan+"', '"+tgl_masuk+"', '"+tgl_selesai+"')";
           
               Statement perintah = koneksiDB.createStatement();
               perintah.execute(sql);
               JOptionPane.showMessageDialog(null, "berhasil disimpan");
               
               this.validasi = false;
               this.var_id_pelanggan = null;
               this.var_tanggal_masuk = null;
               this.var_tanggal_selesai = null;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanCucianPST(String id_cucian, String id_pelanggan, String tgl_masuk, String tgl_selesai){
        try {
           
           String sql = "INSERT INTO cucian (ID_Cucian, ID_Pelanggan, Tgl_Masuk, Tgl_Selesai) VALUES (?, ?, ?, ?)";
           String cekPrimary = "SELECT * FROM cucian WHERE ID_Cucian='"+id_cucian+"'"; // Pakai kutip
           
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nID Pelanggan : "+data.getString("ID_Pelanggan")+
                            "\nTanggal Masuk :"+data.getString("Tgl_Masuk")+
                            "\nTanggal Selesai :"+data.getString("Tgl_Selesai"); // PERBAIKAN
               JOptionPane.showMessageDialog(null, "ID Cucian sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_id_pelanggan = data.getString("ID_Pelanggan");
               this.var_tanggal_masuk = data.getString("Tgl_Masuk"); 
               this.var_tanggal_selesai = data.getString("Tgl_Selesai"); 
           }
           else {
               PreparedStatement perintah = koneksiDB.prepareStatement(sql);
               // PERBAIKAN: Gunakan setString untuk tipe data varchar (String)
               perintah.setString(1, id_cucian);
               perintah.setString(2, id_pelanggan);
               perintah.setString(3, tgl_masuk);  // Format 'YYYY-MM-DD'
               perintah.setString(4, tgl_selesai); // Format 'YYYY-MM-DD'
               perintah.executeUpdate();
               JOptionPane.showMessageDialog(null, "Berhasil disimpan");
               
               this.validasi = false; 
               this.var_id_pelanggan = null;
               this.var_tanggal_masuk = null;
               this.var_tanggal_selesai = null;
           }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
    }
    
   
    public void ubahCucianSTS(String id_cucian, String id_pelanggan, String tgl_masuk, String tgl_selesai){
        try {
            // PERBAIKAN: Nama kolom database dan kutip (') untuk varchar
            String sqlUbah = "UPDATE cucian SET ID_Pelanggan='" + id_pelanggan + 
                             "', Tgl_Masuk='" + tgl_masuk + 
                             "', Tgl_Selesai='" + tgl_selesai + 
                             "' WHERE ID_Cucian='" + id_cucian + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    
    public void ubahCucianPST(String id_cucian, String id_pelanggan, String tgl_masuk, String tgl_selesai){
        try {
            // PERBAIKAN: Nama kolom database
            String sqlUbah = "UPDATE cucian SET ID_Pelanggan=?, Tgl_Masuk=?, Tgl_Selesai=? WHERE ID_Cucian=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            // PERBAIKAN: setString dan urutan
            ubah.setString(1, id_pelanggan);
            ubah.setString(2, tgl_masuk);
            ubah.setString(3, tgl_selesai);
            ubah.setString(4, id_cucian); // ID sebagai parameter terakhir (WHERE)
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Versi Statement (STS) untuk Hapus Cucian
    // PERBAIKAN: Hanya perlu 1 parameter (String id_cucian)
    public void hapusCucianSTS(String id_cucian, String id_pelanggan, String tgl_masuk, String tgl_selesai) {
        try {
            // PERBAIKAN: Nama kolom database dan kutip (') untuk varchar
            String sqlHapus = "DELETE FROM cucian WHERE ID_Cucian='" + id_cucian + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Versi PreparedStatement (PST) untuk Hapus Cucian
    // PERBAIKAN: Hanya perlu 1 parameter (String id_cucian)
    public void hapusCucianPST(String id_cucian, String id_pelanggan, String tgl_masuk, String tgl_selesai) {
        try {
            // PERBAIKAN: Nama kolom database
            String sqlHapus = "DELETE FROM cucian WHERE ID_Cucian=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            // PERBAIKAN: setString
            hapus.setString(1, id_cucian);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}