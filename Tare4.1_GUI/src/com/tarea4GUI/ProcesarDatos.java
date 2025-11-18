/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tarea4GUI;

/**
 *
 * @author queza
 */


public class ProcesarDatos {
    
    private String nombres;
    private String apellidos;
    private String matricula;
    private String cuatrimestre;
    
  
    public void capturarDatos (String nombres , String apellidos , String matricula ,String cuatrimestre ){
    
    this.nombres = nombres;
    this.apellidos = apellidos;
    this.matricula = matricula;
    this.cuatrimestre = cuatrimestre;  
    
    }  
   
    
    public String presentarDatos(){
    
    return "Datos del estudiante:"
            + "\nNombres:  " + nombres
            + "\nApellidos: " + apellidos
            + "\nMatricula: " + matricula
            + "\nCuatrimestre: " + cuatrimestre;
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}

