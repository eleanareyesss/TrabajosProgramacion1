/*
Clase A => Objeto   ------>        Clase B => Objeto
       -> Atributo                  Clase A ID=new Clase A(          );
       -> Constructor
       -> Funciones
         •Retornan un valor específico

variables locales o globales
 */
package programacion1_parcial2;

public class EmpleadoPorHora {
    //ATRIBUTOS
    private int codigo;
    private String nombre;
    private double hora;
    
    //CONSTRUCTOR
    public EmpleadoPorHora(int code, String nombre){
     codigo=code;
     this.nombre=nombre;
     hora=0;
    }
    
    public void setHora(double hora){
      this.hora=hora;
    }
    
    public double getHora(){
        return hora;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getCodigo(){
        return codigo;
    }
    
    public double pagar(){
        if(hora>40)
            return ((hora-40)*200)+(40*100);
            return hora*100;        
    }
    
    public void perfil(){
        System.out.println("Codigo: "+codigo+
                         "\nNombre: "+nombre+
                         "\nHoras: "+hora);  
    }

}
