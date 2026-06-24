/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elearning_sekolah.model;

/**
 *
 * @author Raihan
 */
public class ModelMapel {
    
    private String nm_mapel;
    private String guru_mapel;
    
    private ModelGuru guru;
    
    public String getNm_mapel(){
        return nm_mapel;
    }
    
    public void setNm_mapel(String nm_mapel){
        this.nm_mapel = nm_mapel;
    }
    
    public String getGuru_mapel(){
        return guru_mapel;
    }
    
    public void setGuru_mapel(String guru_mapel){
        this.guru_mapel = guru_mapel;
    }
    
}
