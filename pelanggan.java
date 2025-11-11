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
 * @author LENOVO 
 */
public class pelanggan { 
    
    private String database = "pbo_2310010166"; 
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public String var_nama_pelanggan, var_alamat, var_no_hp = null;
    public boolean validasi = false;
    
    public pelanggan (){ 
        try {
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
            
            model.addColumn("ID Pelanggan");    
            model.addColumn("Nama Pelanggan");
            model.addColumn("Alamat");
            model.addColumn("No HP");
            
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
    
    
    public void simpanPelangganSTS(String id_pelanggan, String nama_pelanggan, String alamat, String no_hp){
        try {
           // PERBAIKAN: id_pelanggan adalah varchar, jadi perlu kutip (')
           String cekPrimary = "SELECT * FROM pelanggan WHERE id_pelanggan='"+id_pelanggan+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nNama : "+data.getString("nama_pelanggan")+
                            "\nAlamat :"+data.getString("alamat")+
                            "\nNo HP :"+data.getString("no_hp");
               JOptionPane.showMessageDialog(null, "ID Pelanggan sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nama_pelanggan = data.getString("nama_pelanggan");
               this.var_alamat = data.getString("alamat");
               this.var_no_hp = data.getString("no_hp");
           }
           else{
               
               String sql = "INSERT INTO pelanggan (id_pelanggan, nama_pelanggan, alamat, no_hp) VALUES"
                       + "('"+id_pelanggan+"', '"+nama_pelanggan+"', '"+alamat+"', '"+no_hp+"')";
           
               Statement perintah = koneksiDB.createStatement();
               perintah.execute(sql);
               JOptionPane.showMessageDialog(null, "berhasil disimpan");
               
               this.validasi = false;
               this.var_nama_pelanggan = null;
               this.var_alamat = null;
               this.var_no_hp = null;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    

    public void simpanPelangganPST(String id_pelanggan, String nama_pelanggan, String alamat, String no_hp){
        try {
           String sql = "INSERT INTO pelanggan (id_pelanggan, nama_pelanggan, alamat, no_hp) VALUES (?, ?, ?, ?)";
           // PERBAIKAN: id_pelanggan perlu kutip (')
           String cekPrimary = "SELECT * FROM pelanggan WHERE id_pelanggan='"+id_pelanggan+"'"; 
           
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nNama : "+data.getString("nama_pelanggan")+
                            "\nAlamat :"+data.getString("alamat")+
                            "\nNo HP :"+data.getString("no_hp");
               JOptionPane.showMessageDialog(null, "ID Pelanggan sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nama_pelanggan = data.getString("nama_pelanggan");
               this.var_alamat = data.getString("alamat");
               this.var_no_hp = data.getString("no_hp");
           }
           else {
               PreparedStatement perintah = koneksiDB.prepareStatement(sql);
               // PERBAIKAN: Gunakan setString untuk tipe data varchar (String)
               perintah.setString(1, id_pelanggan);
               perintah.setString(2, nama_pelanggan);
               perintah.setString(3, alamat);
               perintah.setString(4, no_hp);
               perintah.executeUpdate();
               JOptionPane.showMessageDialog(null, "Berhasil disimpan");
               
               this.validasi = false; 
               this.var_nama_pelanggan = null;
               this.var_alamat = null;
               this.var_no_hp = null;
           }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
    }
    

    public void ubahPelangganSTS(String id_pelanggan, String nama_pelanggan, String alamat, String no_hp){
        try {
            // PERBAIKAN: WHERE id_pelanggan perlu kutip (')
            String sqlUbah = "UPDATE pelanggan SET nama_pelanggan='" + nama_pelanggan + 
                             "', alamat='" + alamat + 
                             "', no_hp='" + no_hp + 
                             "' WHERE id_pelanggan='" + id_pelanggan + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahPelangganPST(String id_pelanggan, String nama_pelanggan, String alamat, String no_hp){
        try {
            String sqlUbah = "UPDATE pelanggan SET nama_pelanggan=?, alamat=?, no_hp=? WHERE id_pelanggan=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nama_pelanggan);
            ubah.setString(2, alamat);
            ubah.setString(3, no_hp);
            ubah.setString(4, id_pelanggan); // ID sebagai parameter terakhir (WHERE)
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    

    public void hapusPelangganSTS(String id_pelanggan) {
        try {
            // PERBAIKAN: WHERE id_pelanggan perlu kutip (')
            String sqlHapus = "DELETE FROM pelanggan WHERE id_pelanggan='" + id_pelanggan + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
 
    public void hapusPelangganPST(String id_pelanggan) {
        try {
            String sqlHapus = "DELETE FROM pelanggan WHERE id_pelanggan=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id_pelanggan);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}