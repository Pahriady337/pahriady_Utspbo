package jasalaundry; // Saya tambahkan package dari konteks sebelumnya

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class layanan { // Nama kelas diubah
    
    private String database = "pbo_2310010166";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    // Variabel disesuaikan untuk 'layanan'
    public String var_nama_layanan, var_harga_per_kg = null;
    public boolean validasi = false;
    
    // Constructor diubah
    public layanan (){
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Berhasil koneksi");
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, " Terjadi error:\n"+e.getMessage());
        }
    }
    
    // loadData diubah
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah=koneksiDB.createStatement();
            ResultSet ds=perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model=new DefaultTableModel();
            
            // Kolom disesuaikan
            model.addColumn("ID Layanan");  
            model.addColumn("Nama Layanan");
            model.addColumn("Harga per Kg");
            // Kolom 'Telp' dihapus
            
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
            // Dibiarkan kosong sesuai template
        }
    }
    
    // simpanLayananSTS (diubah dari simpanAnggotaSTS)
    public void simpanLayananSTS(String id_layanan, String nama_layanan, String harga_per_kg){
        try {
           String cekPrimary = "SELECT * FROM layanan WHERE id_layanan='"+id_layanan+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nNama Layanan : "+data.getString("nama_layanan")+
                            "\nHarga per Kg :"+data.getString("harga_per_kg");
               JOptionPane.showMessageDialog(null, "ID Layanan sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nama_layanan = data.getString("nama_layanan");
               this.var_harga_per_kg = data.getString("harga_per_kg");
               // var_telp dihapus
           }
           else{
                // SQL disesuaikan untuk 3 kolom
                String sql = "INSERT INTO layanan VALUES"
                        + "('"+id_layanan+"', '"+nama_layanan+"', '"+harga_per_kg+"')";
            
                Statement perintah = koneksiDB.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "berhasil disimpan");
                
                this.validasi = false;
                this.var_nama_layanan = null;
                this.var_harga_per_kg = null;
                // var_telp dihapus
           }
        }catch(SQLException e){
             JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    // simpanLayananPST (diubah dari simpanAnggotaPST)
    public void simpanLayananPST(String id_layanan, String nama_layanan, String harga_per_kg){
        try {
           // SQL disesuaikan untuk 3 kolom
           String sql = "INSERT INTO layanan (id_layanan, nama_layanan, harga_per_kg) VALUES(?, ?, ?)";
           String cekPrimary = "SELECT * FROM layanan WHERE id_layanan='"+id_layanan+"'";
            
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nNama Layanan : "+data.getString("nama_layanan")+
                            "\nHarga per Kg :"+data.getString("harga_per_kg");
               JOptionPane.showMessageDialog(null, "ID Layanan sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nama_layanan = data.getString("nama_layanan"); // Disesuaikan dari "Nama"
               this.var_harga_per_kg = data.getString("harga_per_kg"); // Disesuaikan dari "status"
               // var_telp dihapus
           }
           else {
               PreparedStatement perintah = koneksiDB.prepareStatement(sql);
               perintah.setString(1, id_layanan);
               perintah.setString(2, nama_layanan);
               perintah.setString(3, harga_per_kg);
               // parameter ke-4 dihapus
               perintah.executeUpdate();
               JOptionPane.showMessageDialog(null, "Berhasil disimpan");
               
                this.validasi = true;
                this.var_nama_layanan = nama_layanan;
                this.var_harga_per_kg = harga_per_kg;
                // var_telp dihapus
           }
        }catch(Exception e){
             JOptionPane.showMessageDialog(null, e.getMessage());
             System.out.print(e.getMessage());
        }
        
    }
    
    // ubahLayananSTS (diubah dari ubahAnggotaSTS)
    public void ubahLayananSTS(String id_layanan, String nama_layanan, String harga_per_kg){
        try {
            // SQL disesuaikan
            String sqlUbah = "UPDATE layanan SET nama_layanan='" + nama_layanan + 
                             "', harga_per_kg='" + harga_per_kg + 
                             "' WHERE id_layanan='" + id_layanan + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // ubahLayananPST (diubah dari ubahAnggotaPST)
    public void ubahLayananPST(String id_layanan, String nama_layanan, String harga_per_kg){
        try {
            // SQL disesuaikan
            String sqlUbah = "UPDATE layanan SET nama_layanan=?, harga_per_kg=? WHERE id_layanan=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nama_layanan);
            ubah.setString(2, harga_per_kg);
            ubah.setString(3, id_layanan); // ID pindah ke parameter 3
            // parameter ke-4 dihapus
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // hapusLayananSTS (diubah dari hapusAnggotaSTS)
    public void hapusLayananSTS(String id_layanan) {
        try {
            String sqlHapus = "DELETE FROM layanan WHERE id_layanan='" + id_layanan + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // hapusLayananPST (diubah dari hapusAnggotaPST)
    public void hapusLayananPST(String id_layanan) {
        try {
            String sqlHapus = "DELETE FROM layanan WHERE id_layanan=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id_layanan);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}