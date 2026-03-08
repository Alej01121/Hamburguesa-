package com.sena;

public class hamburguesa {
 //Definimos los atributos 
  public String pan;
  public String carne;
  public String queso;
  public String lechuga;
  public String tomate;
  public String salsa;

// Constructor vacio

   public hamburguesa(){
   }   

   public hamburguesa(String pan, String carne, String queso, String lechuga,  String tomate, String salsa){
    this.pan = pan;
    this.carne = carne;
    this.queso = queso;
    this.lechuga = lechuga;
    this.tomate = tomate;
    this.salsa = salsa;

   }


   public String getpan(){
    return pan;
   }

   public String getcarne(){
    return carne;
   }

   public String getqueso(){
    return queso;
   }

   public String getlechuga(){
    return lechuga;
   }

   public String gettomate(){
    return tomate;
   }

   public String getsalsa(){
    return salsa;
   }

   public void setpan (String pan){
    this.pan = pan;
   }
   public void setcarne (String carne){
    this.carne = carne;
   }
   public void setqueso (String queso){
    this.queso = queso;
   }
   public void setlechuga (String lechuga){
    this.lechuga = lechuga;
   }
   public void settomate (String tomate){
    this.tomate = tomate;
   }
   public void setsalsa (String salsa){
    this.salsa = salsa;
   }

   public String menu(){
    return "la hamburguesa tiene: " ;

   }




}
