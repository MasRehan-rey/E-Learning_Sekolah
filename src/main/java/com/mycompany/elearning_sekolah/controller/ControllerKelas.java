/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elearning_sekolah.controller;
//import
import com.mycompany.elearning_sekolah.koneksi.koneksi;
import com.mycompany.elearning_sekolah.model.ModelKelas;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Raihan
 */
public class ControllerKelas {
    Connection cn = koneksi.getConnection();
    
    /**
     *
     * @param kelas
     */
    public void tambah(ModelKelas kelas){
        try {
            
            String sql = "INSERT INTO kelas VALUES('"
                    +kelas.getIdkelas()+"','"
                    +kelas.getKelas()+"')";
            
            cn.createStatement().executeUpdate(sql);
            
            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void edit(ModelKelas kelas){
        
            try {
               
                String sql = "UPDATE kelas SET "
                    + "kelas='" + kelas.getKelas() + "' "
                    + "WHERE idkelas='" + kelas.getIdkelas() + "'";
                
                cn.createStatement().executeUpdate(sql);
                
                JOptionPane.showMessageDialog(null, "Data berhasil diubah");
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void hapus(String idkelas){
        try {
            
            String sql = "DELETE FROM kelas "
                + "WHERE idkelas='" + idkelas + "'";
            
            cn.createStatement().executeUpdate(sql);
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void tampil (DefaultTableModel model){
        
        model.setRowCount(0);
        try {
            
            String sql = "SELECT * FROM kelas";
            
            ResultSet rs = cn.createStatement().executeQuery(sql);
            
            while(rs.next()){
                
                Object[]data = {
                    rs.getString("idkelas"),
                    rs.getString("kelas")
                };
                
                model.addRow(data);
            }
                    
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
