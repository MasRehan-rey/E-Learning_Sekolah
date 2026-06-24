/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elearning_sekolah.controller;
//import
import com.mycompany.elearning_sekolah.koneksi.koneksi;
import com.mycompany.elearning_sekolah.model.ModelMapel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Raihan
 */
public class ControllerMapel {
    Connection cn = koneksi.getConnection();
    
    /**
     *
     * @param mapel
     */
    public void tambah(ModelMapel mapel){
        try {
            
            String sql = "INSERT INTO mapel VALUES('"
                    +mapel.getNm_mapel()+"','"
                    +mapel.getGuru_mapel()+"')";
            
            cn.createStatement().executeUpdate(sql);
            
            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void edit(ModelMapel mapel){
        
            try {
               
                String sql = "UPDATE mapel SET "
                    + "guru_mapel='" + mapel.getGuru_mapel() + "' "
                    + "WHERE nm_mapel='" + mapel.getNm_mapel() + "'";
                
                cn.createStatement().executeUpdate(sql);
                
                JOptionPane.showMessageDialog(null, "Data berhasil diubah");
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void hapus(String nm_mapel){
        try {
            
            String sql = "DELETE FROM mapel "
                + "WHERE nm_mapel='" + nm_mapel + "'";
            
            cn.createStatement().executeUpdate(sql);
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void tampil (DefaultTableModel model){
        
        model.setRowCount(0);
        try {
            
            String sql =
"SELECT m.nm_mapel, g.nama " +
"FROM mapel m " +
"JOIN guru g ON m.guru_mapel = g.idguru";
            
            ResultSet rs = cn.createStatement().executeQuery(sql);
            
            while(rs.next()){
                
              Object[] data = {
    rs.getString("nm_mapel"),
    rs.getString("nama")
};
                
                model.addRow(data);
            }
                    
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
