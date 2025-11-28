
package programacion1_parcial2;

public class Empresa {
  private String nombreEmpresa;
  private EmpleadoPorHora empleados[];
  private int contar=0;
  
  public Empresa(String name, int maxP){
      nombreEmpresa=name;
      empleados=new EmpleadoPorHora[maxP];
  }
  
  public EmpleadoPorHora buscar(int code){
    for(EmpleadoPorHora eph:empleados){
        if(eph!=null && eph.getCodigo()==code){
            return eph;
        }
    }
    return null;
  }
  
  //Aggregar empleado
  public boolean agregarEmpleado(int code, String name){
      if(buscar(code)==null){
          for(int pos=0; pos<empleados.length; pos++){
              if(empleados[pos]==null){
                empleados[pos]=new EmpleadoPorHora(code, name);
                return true;
              }
          }
      }
      return false;
  }
  
  //Agregar empleado
 /* public boolean agregarE(int code, String name){
     if(buscar(code)==null && contar<empleados.length){
         empleados[contar]=new EmpleadoPorHora(code, name);
         contar++;
         return true;
     }
     return false;
  }*/
  
  public void lista(){
      for(EmpleadoPorHora eph:empleados){
          if(eph!=null){
              eph.perfil();
          }
      }
  }
  
  public double pagarEmpleado(int code){
      EmpleadoPorHora empleado=buscar(code);
      if (empleado!=null) {
          return empleado.pagar();
      } 
      return 0.0;
  }

  public void setHorasTrabajo(int code, double hour){
      EmpleadoPorHora empleado = buscar(code);
      if (empleado!=null) {
          empleado.setHora(hour);
      }
  }

}
