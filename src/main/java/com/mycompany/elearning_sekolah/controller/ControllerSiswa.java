/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elearning_sekolah.controller;
//import
import com.mycompany.elearning_sekolah.koneksi.koneksi;
import com.mycompany.elearning_sekolah.model.ModelSiswa;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Raihan
 */
public class ControllerSiswa {
    Connection cn = koneksi.getConnection();
    
    /**
     *
     * @param kelas
     */
    public void tambah(ModelSiswa siswa){
        try {
            
            String sql = "INSERT INTO siswa VALUES('"
                    +siswa.getIdsiswa()+"','"
                    +siswa.getNama()+"','"
                    +siswa.getTtl()+"','"
                    +siswa.getJk()+"','"
                    +siswa.getAlamat()+"','"
                    +siswa.getIdkelas()+"')";
            
            cn.createStatement().executeUpdate(sql);
            
            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void edit(ModelSiswa siswa){

    try {

        String sql = "UPDATE siswa SET "
                + "nama='" + siswa.getNama() + "',"
                + "ttl='" + siswa.getTtl() + "',"
                + "jk='" + siswa.getJk() + "',"
                + "alamat='" + siswa.getAlamat() + "',"
                + "idkelas='" + siswa.getIdkelas() + "' "
                + "WHERE idsiswa='" + siswa.getIdsiswa() + "'";

        cn.createStatement().executeUpdate(sql);

        JOptionPane.showMessageDialog(null,
                "Data berhasil diubah");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
    
    public void hapus(String idsiswa){
        try {
            
            String sql = "DELETE FROM siswa "
                + "WHERE idsiswa='" + idsiswa + "'";
            
            cn.createStatement().executeUpdate(sql);
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void tampil (DefaultTableModel model){
        
        model.setRowCount(0);
        try {
            
            String sql = "SELECT siswa.*, kelas.kelas "
                + "FROM siswa "
                + "JOIN kelas ON siswa.idkelas = kelas.idkelas";
            
            ResultSet rs = cn.createStatement().executeQuery(sql);
            
            while(rs.next()){
                
                Object[]data = {
                    rs.getString("idsiswa"),
                    rs.getString("nama"),
                    rs.getString("ttl"),
                    rs.getString("jk"),
                    rs.getString("alamat"),
                    rs.getString("idkelas")
                };
                
                model.addRow(data);
            }
                    
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
