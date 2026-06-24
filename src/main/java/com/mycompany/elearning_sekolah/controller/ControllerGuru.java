/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elearning_sekolah.controller;

//import
import com.mycompany.elearning_sekolah.koneksi.koneksi;
import com.mycompany.elearning_sekolah.model.ModelGuru;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Raihan
 */
public class ControllerGuru {
    Connection cn = koneksi.getConnection();
    
    /**
     *
     * @param guru
     */
    public void tambah(ModelGuru guru){
        try {
            
            String sql = "INSERT INTO guru VALUES('"
                    +guru.getIdguru()+"','"
                    +guru.getNama()+"','"
                    +guru.getAlamat()+"')";
            
            cn.createStatement().executeUpdate(sql);
            
            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
  public void edit(ModelGuru guru){

    try {

        String sql = "UPDATE guru SET "
                + "nama='" + guru.getNama() + "', "
                + "alamat='" + guru.getAlamat() + "' "
                + "WHERE idguru='" + guru.getIdguru() + "'";

        cn.createStatement().executeUpdate(sql);

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil diubah"
        );

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );
    }
}
    
    public void hapus(String idguru){
        try {
            
            String sql = "DELETE FROM guru "
                + "WHERE idguru='" + idguru + "'";
            
            cn.createStatement().executeUpdate(sql);
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void tampil (DefaultTableModel model){
        
        model.setRowCount(0);
        try {
            
            String sql = "SELECT * FROM guru";
            
            ResultSet rs = cn.createStatement().executeQuery(sql);
            
            while(rs.next()){
                
                Object[]data = {
                    rs.getString("idguru"),
                    rs.getString("nama"),
                    rs.getString("alamat")
                };
                
                model.addRow(data);
            }
                    
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
