package jasalaundry;

// Impor yang diperlukan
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

public class transaksi { // Nama kelas diubah
    // --- Koneksi (Sesuai template Anda) ---
    private String database = "pbo_2310010166";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    // --- Variabel disesuaikan untuk 'transaksi' ---
    public String var_id_cucian, var_tanggal_bayar, var_jumlah_bayar = null;
    public boolean validasi = false;
    
    // --- Constructor diubah ---
    public transaksi (){
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Berhasil koneksi");
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, " Terjadi error:\n"+e.getMessage());
        }
    }
    
    // --- loadData diubah ---
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah=koneksiDB.createStatement();
            ResultSet ds=perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model=new DefaultTableModel();
            
            // Nama Kolom disesuaikan
            model.addColumn("ID Transaksi"); 
            model.addColumn("ID Cucian");
            model.addColumn("Tanggal Bayar");
            model.addColumn("Jumlah Bayar");
            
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
            // Dibiarkan kosong sesuai template Anda
        }
    }
    
    // --- simpanTransaksiSTS (diubah) ---
    public void simpanTransaksiSTS(String id_transaksi, String id_cucian, String tanggal_bayar, String jumlah_bayar){
        try {
           String cekPrimary = "SELECT * FROM transaksi WHERE id_transaksi='"+id_transaksi+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nID Cucian : "+data.getString("id_cucian")+
                            "\nTanggal Bayar :"+data.getString("tanggal_bayar")+
                            "\nJumlah Bayar :"+data.getString("jumlah_bayar");
               JOptionPane.showMessageDialog(null, "ID Transaksi sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_id_cucian = data.getString("id_cucian");
               this.var_tanggal_bayar = data.getString("tanggal_bayar");
               this.var_jumlah_bayar = data.getString("jumlah_bayar");
           }
           else{
                String sql = "INSERT INTO transaksi VALUES"
                        + "('"+id_transaksi+"', '"+id_cucian+"', '"+tanggal_bayar+"', '"+jumlah_bayar+"')";
            
                Statement perintah = koneksiDB.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "berhasil disimpan");
                
                this.validasi = false;
                this.var_id_cucian = null;
                this.var_tanggal_bayar = null;
                this.var_jumlah_bayar = null;
           }
        }catch(SQLException e){
             JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    // --- simpanTransaksiPST (diubah) ---
    public void simpanTransaksiPST(String id_transaksi, String id_cucian, String tanggal_bayar, String jumlah_bayar){
        try {
           String sql = "INSERT INTO transaksi (id_transaksi, id_cucian, tanggal_bayar, jumlah_bayar) VALUES(?, ?, ?, ?)";
           String cekPrimary = "SELECT * FROM transaksi WHERE id_transaksi='"+id_transaksi+"'";
            
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nID Cucian : "+data.getString("id_cucian")+
                            "\nTanggal Bayar :"+data.getString("tanggal_bayar")+
                            "\nJumlah Bayar :"+data.getString("jumlah_bayar");
               JOptionPane.showMessageDialog(null, "ID Transaksi sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_id_cucian = data.getString("id_cucian");
               this.var_tanggal_bayar = data.getString("tanggal_bayar");
               this.var_jumlah_bayar = data.getString("jumlah_bayar");
           }
           else {
               PreparedStatement perintah = koneksiDB.prepareStatement(sql);
               perintah.setString(1, id_transaksi);
               perintah.setString(2, id_cucian);
               perintah.setString(3, tanggal_bayar);
               perintah.setString(4, jumlah_bayar); // Diperlakukan sebagai String
               perintah.executeUpdate();
               JOptionPane.showMessageDialog(null, "Berhasil disimpan");
               
               // Sesuai template Anda
               this.validasi = true; 
               this.var_id_cucian = id_cucian;
               this.var_tanggal_bayar = tanggal_bayar;
               this.var_jumlah_bayar = jumlah_bayar;
           }
        }catch(Exception e){
             JOptionPane.showMessageDialog(null, e.getMessage());
             System.out.print(e.getMessage());
        }
        
    }
    
    // --- ubahTransaksiSTS (diubah) ---
    public void ubahTransaksiSTS(String id_transaksi, String id_cucian, String tanggal_bayar, String jumlah_bayar){
        try {
            String sqlUbah = "UPDATE transaksi SET id_cucian='" + id_cucian + 
                             "', tanggal_bayar='" + tanggal_bayar + 
                             "', jumlah_bayar='" + jumlah_bayar + "' " + // Diperlakukan sebagai String
                             "WHERE id_transaksi='" + id_transaksi + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // --- ubahTransaksiPST (diubah) ---
    public void ubahTransaksiPST(String id_transaksi, String id_cucian, String tanggal_bayar, String jumlah_bayar){
        try {
            String sqlUbah = "UPDATE transaksi SET id_cucian=?, tanggal_bayar=?, jumlah_bayar=? WHERE id_transaksi=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, id_cucian);
            ubah.setString(2, tanggal_bayar);
            ubah.setString(3, jumlah_bayar); // Diperlakukan sebagai String
            ubah.setString(4, id_transaksi);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // --- hapusTransaksiSTS (diubah) ---
    public void hapusTransaksiSTS(String id_transaksi) {
        try {
            String sqlHapus = "DELETE FROM transaksi WHERE id_transaksi='" + id_transaksi + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // --- hapusTransaksiPST (diubah) ---
    public void hapusTransaksiPST(String id_transaksi) {
        try {
            String sqlHapus = "DELETE FROM transaksi WHERE id_transaksi=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id_transaksi);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}