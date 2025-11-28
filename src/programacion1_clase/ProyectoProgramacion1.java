/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_clase;
import java.util.Scanner;

/**
 *
 * @author elean
 */
    public class ProyectoProgramacion1 {
    public static void main(String[] args){

    Scanner leer=new Scanner(System.in);
    leer.useDelimiter("\n");

    //VARIABLES GENERALES
    boolean verdadero=false, numero_ID=false, letra_nombre=false, validar_edad=false, aceptar_genero=false;
    boolean repetir=false;
    String nombre="", identidad="", edad="", genero="", codigo="";
    String cancelar="", cancelar1="", cancelar2="", cancelar3="", answer="";
    int edad1=0, contador=1;
    double dolar=24.65, subtotal=0, impuesto=0, total=0, descuento=0;
    double subtotales=0, impuestos=0, descuentos=0, totales=0;
    String porcentaje="0%";
    String tipoDescuento="N/A", codigoCancelar="";
    String origen_destino="", asientoFacturado="";

    //ASIENTOS SPS-ROATÁN
    String silla_01="A1", silla_02="B1", silla_03="C1", silla_04="D1";
    String silla_05="A2", silla_06="B2", silla_07="C2", silla_08="D2";
    //VARIABLES SPS-ROATÁN
    int asientos_sps=0, cantidad_pasajeros_sps=0;
    String seleccion_sps=" ", numeroAsiento="";
    boolean silla01=true, silla02=true, silla03=true, silla04=true;
    boolean silla05=true, silla06=true, silla07=true, silla08=true;
    double precio_sps=165.7, montoRuta_sps=0, montoTotal_sps=0, costoRuta_sps=1200.7, costoTotal_sps=0;
    String origen_destino1="SAN PEDRO SULA → ROATÁN", datosRuta012="", listaPasajeros12="";

    
    String origen_destino3="TEGUCIGALPA → SAN PEDRO SULA";
    String origen_destino4="CEIBA → ROATÁN";

    //ASIENTOS COMAYAGUA-ROATÁN
    String silla_09="A1", silla_10="B1", silla_11="C1", silla_12="D1";
    String silla_13="A2", silla_14="B2", silla_15="C2", silla_16="D2";
    String silla_17="A3", silla_18="B3", silla_19="C3", silla_20="D3";
    String silla_21="A4", silla_22="B4", silla_23="C4", silla_24="D4";
    //VARIABLES GENERALES COMAYAGUA-ROATÁN
    int asientos_xpl=0, cantidad_pasajeros_xpl=0;
    String seleccion_xpl=" ", numeroAsiento1="";
    boolean silla09=true, silla10=true, silla11=true, silla12=true;
    boolean silla13=true, silla14=true, silla15=true, silla16=true;
    boolean silla17=true, silla18=true, silla19=true, silla20=true;
    boolean silla21=true, silla22=true, silla23=true, silla24=true;
    double precio_xpl=278.9, montoRuta_xpl=0, montoTotal_xpl=0, costoRuta_xpl=4500, costoTotal_xpl=0;
    String origen_destino2="COMAYAGUA → ROATÁN", datosRuta013="";    

    
    //ASIENTOS TEGUCIGALPA-SPS
    /*
    String silla_25="A1", silla_26="B1", silla_27="C1", silla_28="D1";
    String silla_29="A2", silla_30="B2", silla_31="C2", silla_32="D2";
    String silla_33="A3", silla_34="B3";
    */
    //ASIENTOS CEIBA-ROATAN
    /*
    String silla_35="A1", silla_36="B1", silla_37="C1", silla_38="D1";
    String silla_39="A2", silla_40="B2", silla_41="C2", silla_42="D2";
    String silla_43="A3", silla_44="B3", silla_45="C3", silla_46="D3";
    String silla_47="A4", silla_48="B4", silla_49="C4", silla_50="D4";
    String silla_51="A5", silla_52="B5", silla_53="C5", silla_54="D5";       
    */
    int opcion=0;

    while (opcion!=4){
    System.out.println("····································");
    System.out.println("|           MENÚ PRINCIPAL         |");
    System.out.println("····································");
    System.out.println("¦            1) Boleteria          ¦");
    System.out.println("¦          2) Despachar Vuelo      ¦");
    System.out.println("¦            3) Reportes           ¦");
    System.out.println("¦          4) Cerrar Programa      ¦");
    System.out.println("····································");
    System.out.print("Ingrese una opción (1/2/3/4): ");
    opcion=leer.nextInt();

    switch (opcion){
    case 1: 
    int respuesta=0;        
    while (respuesta!=3){                
    System.out.println("\n");        
    System.out.println("····································");
    System.out.println("              BOLETERIA             ");
    System.out.println("····································");
    System.out.println("¦          1) Vender Ticket        ¦");
    System.out.println("¦         2) Cancelar Ticket       ¦");
    System.out.println("¦    3) Regresar al Menú Principal ¦");
    System.out.println("····································");
    System.out.print("Ingrese una opción (1/2/3/4): ");
    respuesta=leer.nextInt();


    OUTER:
    switch (respuesta) {
        case 1:
            System.out.println("\n");
            System.out.println("==============================================");
            System.out.println("                  VENDER BOLETO               ");
            System.out.println("==============================================");
            System.out.println("| N# Vuelo     Origen      Destino    Precio  |");
            System.out.println("|_____________________________________________|");
            System.out.println("¦  HN012      SPS          Roatán     $165.7  ¦");
            System.out.println("¦  HN013      Comayagua    Roatán     $278.9  ¦");
            System.out.println("¦  HN016      Tegucigalpa  SPS        $125.8  ¦");
            System.out.println("¦  HN019      Ceiba        Roatán     $124.9  ¦");
            System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
            System.out.print("Ingrese número de vuelo: ");
            String numeroVuelo=leer.next().toUpperCase();

                switch (numeroVuelo) {
                    case "HN012":
                        while(repetir==false){
                        System.out.println("\n");
                        System.out.println("====================================");
                        System.out.println("      SAN PERDO SULA »»» ROATÁN     ");
                        System.out.println("===================================="); 
                        System.out.println("");
                            System.out.println("  DISPONIBILIDAD DE ASIENTOS  ");
                            System.out.println("------------------------------"); 
                            System.out.println("  "+silla_01+" || "+silla_02+" ||    || "+silla_03+" || "+silla_04);
                            System.out.println("  "+silla_05+" || "+silla_06+" ||    || "+silla_07+" || "+silla_08);
                            System.out.println("------------------------------");
                            System.out.println("    ¡TENEMOS "+(8-asientos_sps)+" DISPONIBLES!");

                            if (asientos_sps==8) {
                            System.out.println("NO HAY BOLETOS, AVION LISTO PARA DESPACHAR");
                                if(contador>1){
                                System.out.println("");
                                System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                                System.out.println("|              TOTAL POR TODO            |");
                                System.out.println("|________________________________________|");
                                System.out.println("| SUBTOTAL: L."+subtotales);
                                System.out.println("| DESCUENTO: L."+descuentos);
                                System.out.println("| IMPUESTO: L."+impuestos);
                                System.out.println("| TOTAL A PAGAR: L."+totales);
                                System.out.println("|________________________________________|");
                            }                                    
                            break;
                            }
                            else if(asientos_sps<=8){
                            while(verdadero==false){                                        
                            System.out.print("Seleccione un asiento: ");
                            seleccion_sps=leer.next().toUpperCase();
                            switch (seleccion_sps){
                                case "A1": 
                                    if (silla01==true){
                                      silla_01="XX";
                                      codigo="SPS01";
                                      numeroAsiento="01";
                                      silla01=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla01==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE");  
                                    }
                                    break;
                                case "B1":
                                    if (silla02==true){
                                      silla_02="XX";
                                      codigo="SPS02";
                                      numeroAsiento="02";
                                      silla02=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla02==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "C1":
                                    if (silla03==true){
                                      silla_03="XX"; 
                                      codigo="SPS03";
                                      numeroAsiento="03";
                                      silla03=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla03==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "D1": 
                                    if (silla04==true){
                                      silla_04="XX";
                                      codigo="SPS04";
                                      numeroAsiento="04";
                                      silla04=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla04==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "A2": 
                                    if (silla05==true){
                                      silla_05="XX";
                                      codigo="SPS05";
                                      numeroAsiento="05";
                                      silla05=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla05==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "B2": 
                                    if (silla06==true){
                                      silla_06="XX";
                                      codigo="SPS06";
                                      numeroAsiento="06";
                                      silla06=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla06==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "C2": 
                                    if (silla07==true){
                                      silla_07="XX";
                                      codigo="SPS07";
                                      numeroAsiento="07";
                                      silla07=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla07==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "D2":
                                    if (silla08==true){
                                      silla_08="XX";
                                      codigo="SPS08";
                                      numeroAsiento="08";
                                      silla08=false;
                                      verdadero=true;
                                      asientos_sps++;
                                    } else if(silla08==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                default:
                                    System.out.println("NO SE ENCUENTRA DICHO ASIENTO EN ESTE VUELO");
                                    break;
                            }
                            }
                            verdadero=false;
                        }
                            System.out.println("\n_______________DATOS DEL PASAJERO_______________");
                            System.out.println("Ejemplo 0000-0000-00000");
                            while(numero_ID==false){                                    
                            System.out.print("Número de Identidad: ");
                            identidad=leer.next(); 
                            if(identidad.matches("\\d{4}-\\d{4}-\\d{5}")) {                                                                        
                                numero_ID=true;
                            }}
                            while(letra_nombre==false){
                            System.out.print("Nombre Completo: ");
                            nombre=leer.next().toUpperCase();
                            if(nombre.matches("^[a-zA-Z\\s]+$")){
                                letra_nombre=true;
                            }}
                            while(validar_edad==false){
                            System.out.print("Edad: ");
                            edad=leer.next();
                            if(edad.matches("\\d+")) {
                                validar_edad=true;
                            }}
                            while(aceptar_genero==false){
                            System.out.print("Genero (F o M): ");
                            genero=leer.next().toUpperCase();
                            if (genero.length() == 1 && (genero.equalsIgnoreCase("f") || genero.equalsIgnoreCase("m"))) {
                                if (genero.equalsIgnoreCase("f")) {
                                    aceptar_genero=true;
                                    genero="FEMENINO";
                                } else {
                                    aceptar_genero=true;
                                    genero="MASCULINO";
                            }}}                                    
                            System.out.println("Asiento: "+seleccion_sps);
                            System.out.print("Código de Vuelo: "+codigo);

                            subtotal=precio_sps*dolar;
                            impuesto=subtotal*0.07;
                            edad1=Integer.parseInt(edad);
                            if(edad1>65){
                                descuento=subtotal*0.35;
                                porcentaje="35%";
                                tipoDescuento="Tercera Edad";
                            }
                            total=(subtotal+impuesto)-descuento;
                            asientoFacturado=seleccion_sps;
                            origen_destino=origen_destino1;
                            System.out.println();
                            System.out.println();
                            System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                            System.out.println("|                 FACTURA                |");
                            System.out.println("|________________________________________|");
                            System.out.println(  "| Nombre del Cliente: "+nombre+
                                               "\n| Número de Identidad: "+identidad+
                                               "\n| Edad: "+edad+
                                               "\n| Genero: "+genero+                                            
                                               "\n| Número del Vuelo: "+numeroVuelo+
                                               "\n| Origen y Destino: "+origen_destino+
                                               "\n| Asiento: "+asientoFacturado+
                                               "\n| Codigo de Vuelo: "+codigo+
                                               "\n| Precio Unitario del Boleto: $"+precio_sps+
                                               "\n| Subtotal L."+subtotal+
                                               "\n| Descuento de "+porcentaje+" por "+tipoDescuento+" L."+descuento+
                                               "\n| Impuestos Aéreos del 7%: L."+impuesto+
                                               "\n| Total a Pagar: L."+total);
                            System.out.println("|________________________________________|");
                                subtotales=subtotal+subtotales;
                                impuestos=impuesto+impuestos;
                                descuentos=descuento+descuentos;
                                totales=total+totales;
                                descuento=0;
                                porcentaje="0%";
                                tipoDescuento="N/A";
                                montoRuta_sps=total+montoRuta_sps;
                                montoTotal_sps=total+montoTotal_sps;  
                            listaPasajeros12+=codigo+"/"+"Asiento N°"+asientoFacturado+"."+nombre+"-"+identidad+"_"+edad+"?"+asientoFacturado+"|"+total+"&";
                            cancelar=codigo+"/"+numeroVuelo+" / "+origen_destino+" / "+asientoFacturado+" * "+numeroAsiento+" - "+nombre+" - "+identidad+" - "+edad+" - "+asientoFacturado+"\n"+cancelar;
                            numero_ID=false;
                            letra_nombre=false;
                            aceptar_genero=false;
                            validar_edad=false;

                            System.out.println("¿Desea hacer otra compra? (SI/NO): ");
                            answer=leer.next().toUpperCase();
                            if("SI".equalsIgnoreCase(answer) && asientos_sps>0){
                                repetir=false;
                                contador++;
                            }else if (asientos_sps==8){
                                System.out.println("NO HAY MÁS BOLETOS");
                                if(contador>1){
                                System.out.println("");
                                System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                                System.out.println("|              TOTAL POR TODO            |");
                                System.out.println("|________________________________________|");
                                System.out.println("| SUBTOTAL: L."+subtotales);
                                System.out.println("| DESCUENTO: L."+descuentos);
                                System.out.println("| IMPUESTO: L."+impuestos);
                                System.out.println("| TOTAL A PAGAR: L."+totales);
                                System.out.println("|________________________________________|");
                            }                                        
                                repetir=true;
                            }else if("NO".equalsIgnoreCase(answer)){
                        if(contador>1){
                                System.out.println("");
                                System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                                System.out.println("|              TOTAL POR TODO            |");
                                System.out.println("|________________________________________|");
                                System.out.println("| SUBTOTAL: L."+subtotales);
                                System.out.println("| DESCUENTO: L."+descuentos);
                                System.out.println("| IMPUESTO: L."+impuestos);
                                System.out.println("| TOTAL A PAGAR: L."+totales);
                                System.out.println("|________________________________________|");
                            }                                        
                                repetir=true;
                            }                                    
                           //DATOS DE LA RUTA SPS-ROATÁN
                           datosRuta012=codigo+" - "+numeroAsiento+" - "+nombre+" - "+identidad+" - "+asientoFacturado+"\n"+datosRuta012; 
                           cantidad_pasajeros_sps++;
                            }
                        subtotales=0;
                        impuestos=0;
                        descuentos=0;
                        totales=0;                                
                        contador=1;                                
                        repetir=false;   

                        break;
                    case "HN013":
                        while(repetir==false){
                        System.out.println("\n");
                        System.out.println("====================================");
                        System.out.println("        COMAYAGUA »»» ROATÁN        ");
                        System.out.println("====================================");
                        System.out.println("");
                            System.out.println("  DISPONIBILIDAD DE ASIENTOS  ");
                            System.out.println("------------------------------"); 
                            System.out.println("  "+silla_09+" || "+silla_10+" ||    || "+silla_11+" || "+silla_12);
                            System.out.println("  "+silla_13+" || "+silla_14+" ||    || "+silla_15+" || "+silla_16);
                            System.out.println("  "+silla_17+" || "+silla_18+" ||    || "+silla_19+" || "+silla_20);
                            System.out.println("  "+silla_21+" || "+silla_22+" ||    || "+silla_23+" || "+silla_24);                        
                            System.out.println("------------------------------");
                            System.out.println("    ¡TENEMOS "+(16-asientos_xpl)+" DISPONIBLES!");

                            if (asientos_xpl==16) {
                            System.out.println("NO HAY BOLETOS, AVION LISTO PARA DESPACHAR");
                                if(contador>1){
                                System.out.println("");
                                System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                                System.out.println("|              TOTAL POR TODO            |");
                                System.out.println("|________________________________________|");
                                System.out.println("| SUBTOTAL: L."+subtotales);
                                System.out.println("| DESCUENTO: L."+descuentos);
                                System.out.println("| IMPUESTO: L."+impuestos);
                                System.out.println("| TOTAL A PAGAR: L."+totales);
                                System.out.println("|________________________________________|");
                            }                                    
                            break;
                            }
                            else if(asientos_xpl<=16){
                            while(verdadero==false){                                        
                            System.out.print("Seleccione un asiento: ");
                            seleccion_xpl=leer.next().toUpperCase();
                            switch (seleccion_xpl){
                                case "A1": 
                                    if (silla09==true){
                                      silla_09="XX";
                                      codigo="XPL01";
                                      numeroAsiento1="01";
                                      silla09=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla09==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE");  
                                    }
                                    break;
                                case "B1":
                                    if (silla10==true){
                                      silla_10="XX";
                                      codigo="XPL02";
                                      numeroAsiento1="02";
                                      silla10=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla10==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "C1":
                                    if (silla11==true){
                                      silla_11="XX"; 
                                      codigo="XPL03";
                                      numeroAsiento1="03";
                                      silla11=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla11==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "D1": 
                                    if (silla12==true){
                                      silla_12="XX";
                                      codigo="XPL04";
                                      numeroAsiento1="04";
                                      silla12=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla12==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "A2": 
                                    if (silla13==true){
                                      silla_13="XX";
                                      codigo="XPL05";
                                      numeroAsiento1="05";
                                      silla13=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla13==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "B2": 
                                    if (silla14==true){
                                      silla_14="XX";
                                      codigo="XPL06";
                                      numeroAsiento1="06";
                                      silla14=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla14==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "C2": 
                                    if (silla15==true){
                                      silla_15="XX";
                                      codigo="XPL07";
                                      numeroAsiento1="07";
                                      silla15=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla15==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "D2":
                                    if (silla16==true){
                                      silla_16="XX";
                                      codigo="XPL08";
                                      numeroAsiento1="08";
                                      silla16=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla16==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "A3":
                                    if (silla17==true){
                                      silla_17="XX";
                                      codigo="XPL09";
                                      numeroAsiento1="09";
                                      silla17=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla17==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break; 
                                case "B3": 
                                    if (silla18==true){
                                      silla_18="XX";
                                      codigo="XPL10";
                                      numeroAsiento1="10";
                                      silla18=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla18==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "C3": 
                                    if (silla19==true){
                                      silla_19="XX";
                                      codigo="XPL11";
                                      numeroAsiento1="11";
                                      silla19=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla19==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "D3":
                                    if (silla20==true){
                                      silla_20="XX";
                                      codigo="XPL12";
                                      numeroAsiento1="12";
                                      silla20=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla20==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "A4": 
                                    if (silla21==true){
                                      silla_21="XX";
                                      codigo="XPL13";
                                      numeroAsiento1="13";
                                      silla21=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla21==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;                        
                                case "B4": 
                                    if (silla22==true){
                                      silla_22="XX";
                                      codigo="XPL14";
                                      numeroAsiento1="14";
                                      silla22=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla22==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "C4": 
                                    if (silla23==true){
                                      silla_23="XX";
                                      codigo="XPL15";
                                      numeroAsiento1="15";
                                      silla23=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla23==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;
                                case "D4":
                                    if (silla24==true){
                                      silla_24="XX";
                                      codigo="XPL16";
                                      numeroAsiento1="16";
                                      silla24=false;
                                      verdadero=true;
                                      asientos_xpl++;
                                    } else if(silla24==false) {
                                        System.out.println("ASIENTO NO DISPONIBLE"); 
                                    }                                            
                                    break;                        
                                default:
                                    System.out.println("NO SE ENCUENTRA DICHO ASIENTO EN ESTE VUELO");
                                    break;
                            }
                            }
                            verdadero=false;
                        }
                            System.out.println("\n_______________DATOS DEL PASAJERO_______________");
                            System.out.println("Ejemplo 0000-0000-00000");
                            while(numero_ID==false){                                    
                            System.out.print("Número de Identidad: ");
                            identidad=leer.next(); 
                            if(identidad.matches("\\d{4}-\\d{4}-\\d{5}")) {                                                                        
                                numero_ID=true;
                            }}
                            while(letra_nombre==false){
                            System.out.print("Nombre Completo: ");
                            nombre=leer.next().toUpperCase();
                            if(nombre.matches("^[a-zA-Z\\s]+$")){
                                letra_nombre=true;
                            }}
                            while(validar_edad==false){
                            System.out.print("Edad: ");
                            edad=leer.next();
                            if(edad.matches("\\d+")) {
                                validar_edad=true;
                            }}
                            while(aceptar_genero==false){
                            System.out.print("Genero (F o M): ");
                            genero=leer.next().toUpperCase();
                            if (genero.length() == 1 && (genero.equalsIgnoreCase("f") || genero.equalsIgnoreCase("m"))) {
                                if (genero.equalsIgnoreCase("f")) {
                                    aceptar_genero=true;
                                    genero="FEMENINO";
                                } else {
                                    aceptar_genero=true;
                                    genero="MASCULINO";
                            }}}                                    
                            System.out.println("Asiento: "+seleccion_xpl);
                            System.out.print("Código de Vuelo: "+codigo);

                            subtotal=precio_xpl*dolar;
                            impuesto=subtotal*0.07;
                            edad1=Integer.parseInt(edad);
                            if(edad1>65){
                                descuento=subtotal*0.35;
                                porcentaje="35%";
                                tipoDescuento="Tercera Edad";
                            }
                            total=(subtotal+impuesto)-descuento;
                            asientoFacturado=seleccion_xpl;
                            origen_destino=origen_destino2;
                            System.out.println();
                            System.out.println();
                            System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                            System.out.println("|                 FACTURA                |");
                            System.out.println("|________________________________________|");
                            System.out.println(  "| Nombre del Cliente: "+nombre+
                                               "\n| Número de Identidad: "+identidad+
                                               "\n| Edad: "+edad+
                                               "\n| Genero: "+genero+                                            
                                               "\n| Número del Vuelo: "+numeroVuelo+
                                               "\n| Origen y Destino: "+origen_destino+
                                               "\n| Asiento: "+asientoFacturado+
                                               "\n| Codigo de Vuelo: "+codigo+
                                               "\n| Precio Unitario del Boleto: $"+precio_xpl+
                                               "\n| Subtotal L."+subtotal+
                                               "\n| Descuento de "+porcentaje+" por "+tipoDescuento+" L."+descuento+
                                               "\n| Impuestos Aéreos del 7%: L."+impuesto+
                                               "\n| Total a Pagar: L."+total);
                            System.out.println("|________________________________________|");
                                subtotales=subtotal+subtotales;
                                impuestos=impuesto+impuestos;
                                descuentos=descuento+descuentos;
                                totales=total+totales;
                                descuento=0;
                                porcentaje="0%";
                                tipoDescuento="N/A";
                                montoRuta_xpl=total+montoRuta_xpl;
                                montoTotal_xpl=total+montoTotal_xpl;    
                            cancelar1=codigo+" / "+numeroVuelo+" / "+origen_destino+" / "+asientoFacturado+" * "+numeroAsiento1+" - "+nombre+" - "+identidad+" - "+edad+" - "+asientoFacturado+"\n"+cancelar1;
                            numero_ID=false;
                            letra_nombre=false;
                            aceptar_genero=false;
                            validar_edad=false;

                            System.out.println("¿Desea hacer otra compra? (SI/NO): ");
                            answer=leer.next().toUpperCase();
                            if("SI".equalsIgnoreCase(answer) && asientos_xpl>0){
                                repetir=false;
                                contador++;
                            }else if (asientos_xpl==16){
                                System.out.println("NO HAY MÁS BOLETOS");
                                if(contador>1){
                                System.out.println("");
                                System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                                System.out.println("|              TOTAL POR TODO            |");
                                System.out.println("|________________________________________|");
                                System.out.println("| SUBTOTAL: L."+subtotales);
                                System.out.println("| DESCUENTO: L."+descuentos);
                                System.out.println("| IMPUESTO: L."+impuestos);
                                System.out.println("| TOTAL A PAGAR: L."+totales);
                                System.out.println("|________________________________________|");
                            }                                        
                                repetir=true;
                            }else if("NO".equalsIgnoreCase(answer)){
                        if(contador>1){
                                System.out.println("");
                                System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
                                System.out.println("|              TOTAL POR TODO            |");
                                System.out.println("|________________________________________|");
                                System.out.println("| SUBTOTAL: L."+subtotales);
                                System.out.println("| DESCUENTO: L."+descuentos);
                                System.out.println("| IMPUESTO: L."+impuestos);
                                System.out.println("| TOTAL A PAGAR: L."+totales);
                                System.out.println("|________________________________________|");
                            }                                        
                                repetir=true;
                            }                                    
                           //DATOS DE LA RUTA COMAYAGUA-ROATÁN
                           datosRuta013=codigo+" - "+numeroAsiento1+" - "+nombre+" - "+identidad+" - "+asientoFacturado+"\n"+datosRuta013; 
                           cantidad_pasajeros_xpl++;
                            }
                        subtotales=0;
                        impuestos=0;
                        descuentos=0;
                        totales=0;                                
                        contador=1;                                
                        repetir=false;                        
                        
                        break;
                    case "HN016":
                        System.out.println("\n");
                        System.out.println("====================================");
                        System.out.println("   TEGUCIGALPA »»» SAN PEDRO SULA   ");
                        System.out.println("====================================");
                        break;
                    case "HN019":
                        System.out.println("\n");
                        System.out.println("====================================");
                        System.out.println("           CEIBA »»» ROATÁN         ");
                        System.out.println("====================================");
                        break;
                    default:
                        System.out.println("» NÚMERO DE VUELO INVÁLIDO «");
                        break;
                }
            break;
        case 2:
            System.out.println("\n");
            System.out.println("==============================================");
            System.out.println("                CANCELAR BOLETO               ");
            System.out.println("==============================================");
            System.out.print("Ingrese el Número de Vuelo: ");
            String answers=leer.next().toUpperCase();

            switch(answers){
                case "HN012":
        System.out.print("Ingrese su código de vuelo a cancelar (MAYUSCULAS): "); //Un codigo debe ser original y no modificable
        codigoCancelar = leer.next();

                // Buscar el vuelo a cancelar en la cadena 'cancelar'
                int indice = cancelar.indexOf(codigoCancelar);
                if (indice != -1) {
                int next = cancelar.indexOf("\n", indice);
                if (next != -1) {
                String vueloCancelado = cancelar.substring(indice, next);
                String[] infoVuelo = vueloCancelado.split(" / ");

                numeroVuelo = infoVuelo[1];
                origen_destino = infoVuelo[2];
                asientoFacturado = infoVuelo[3];
                int espacioIndex = asientoFacturado.indexOf(" * ");
                if (espacioIndex != -1) {
                    asientoFacturado = asientoFacturado.substring(0, espacioIndex);
                }

                // Imprimir la información del vuelo a cancelar
                System.out.println("----------------------------------------------");
                System.out.println("Número de Vuelo: " + numeroVuelo);
                System.out.println("Origen y Destino: " + origen_destino);
                System.out.println("Asiento del Pasajero: " + asientoFacturado);
                System.out.println("----------------------------------------------");

                // Preguntar al usuario si realmente desea cancelar el vuelo
                System.out.print("¿Desea cancelar este vuelo? (SI/NO): ");
                String respuestas = leer.next().toUpperCase();
                System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
                if ("SI".equals(respuestas)) {
                    // Eliminar el vuelo cancelado de la cadena 'cancelar'
                    cancelar = cancelar.replace(vueloCancelado + "\n", "");

                    //La actualización de los asientos
                    //HN012
                     if("SPS01".equals(codigoCancelar)){
                         silla_01="A1";
                         silla01=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("SPS02".equals(codigoCancelar)){
                         silla_02="B1";
                         silla02=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("SPS03".equals(codigoCancelar)){
                         silla_03="C1";
                         silla03=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("SPS04".equals(codigoCancelar)){
                         silla_04="D1";
                         silla04=true;
                         cantidad_pasajeros_sps--;  
                         asientos_sps--;
                     } else if("SPS05".equals(codigoCancelar)){
                         silla_05="A2";
                         silla05=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("SPS06".equals(codigoCancelar)){
                         silla_06="B2";
                         silla06=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("SPS07".equals(codigoCancelar)){
                         silla_07="C2";
                         silla07=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("SPS08".equals(codigoCancelar)){
                         silla_08="D2";
                         silla08=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     }
                    System.out.println("Vuelo con código " + codigoCancelar + " ha sido cancelado exitosamente.");
                } else {
                    System.out.println("La cancelación del vuelo ha sido cancelada.");
                }
            } else {
                System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
            }
        } else {
            System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
        }
        break;
                case "HN013":

        System.out.print("Ingrese su código de vuelo a cancelar (MAYUSCULAS): "); //Un codigo debe ser original y no modificable
        codigoCancelar = leer.next();

                // Buscar el vuelo a cancelar en la cadena 'cancelar'
                int indice1 = cancelar1.indexOf(codigoCancelar);
                if (indice1 != -1) {
                int next1 = cancelar1.indexOf("\n", indice1);
                if (next1 != -1) {
                String vueloCancelado1 = cancelar1.substring(indice1, next1);
                String[] infoVuelo1 = vueloCancelado1.split(" / ");

                numeroVuelo = infoVuelo1[1];
                origen_destino = infoVuelo1[2];
                asientoFacturado = infoVuelo1[3];
                int espacioIndex1 = asientoFacturado.indexOf(" * ");
                if (espacioIndex1 != -1) {
                    asientoFacturado = asientoFacturado.substring(0, espacioIndex1);
                }

                // Imprimir la información del vuelo a cancelar
                System.out.println("----------------------------------------------");
                System.out.println("Número de Vuelo: " + numeroVuelo);
                System.out.println("Origen y Destino: " + origen_destino);
                System.out.println("Asiento del Pasajero: " + asientoFacturado);
                System.out.println("----------------------------------------------");

                // Preguntar al usuario si realmente desea cancelar el vuelo
                System.out.print("¿Desea cancelar este vuelo? (SI/NO): ");
                String respuestas1 = leer.next().toUpperCase();
                System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");

                if ("SI".equals(respuestas1)) {
                    // Eliminar el vuelo cancelado de la cadena 'cancelar'
                    cancelar1 = cancelar1.replace(vueloCancelado1 + "\n", "");

                    //La actualización de los asientos
                    //HN013
                     if("XPL01".equals(codigoCancelar)){
                         silla_09="A1";
                         silla09=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL02".equals(codigoCancelar)){
                         silla_10="B1";
                         silla10=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL03".equals(codigoCancelar)){
                         silla_11="C1";
                         silla11=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL04".equals(codigoCancelar)){
                         silla_12="D1";
                         silla12=true;
                         cantidad_pasajeros_xpl--;  
                         asientos_xpl--;
                     } else if("XPL05".equals(codigoCancelar)){
                         silla_13="A2";
                         silla13=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL06".equals(codigoCancelar)){
                         silla_14="B2";
                         silla14=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl++;
                     } else if("XPL07".equals(codigoCancelar)){
                         silla_15="C2";
                         silla15=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("XPL08".equals(codigoCancelar)){
                         silla_16="D2";
                         silla16=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("XPL09".equals(codigoCancelar)){
                         silla_17="A3";
                         silla17=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL10".equals(codigoCancelar)){
                         silla_18="B3";
                         silla18=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL11".equals(codigoCancelar)){
                         silla_19="C3";
                         silla19=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL12".equals(codigoCancelar)){
                         silla_20="D3";
                         silla20=true;
                         cantidad_pasajeros_xpl--;  
                         asientos_xpl--;
                     } else if("XPL13".equals(codigoCancelar)){
                         silla_21="A4";
                         silla21=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl--;
                     } else if("XPL14".equals(codigoCancelar)){
                         silla_22="B4";
                         silla22=true;
                         cantidad_pasajeros_xpl--;
                         asientos_xpl++;
                     } else if("XPL15".equals(codigoCancelar)){
                         silla_23="C4";
                         silla23=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     } else if("XPL16".equals(codigoCancelar)){
                         silla_24="D4";
                         silla24=true;
                         cantidad_pasajeros_sps--;
                         asientos_sps--;
                     }
                    System.out.println("Vuelo con código " + codigoCancelar + " ha sido cancelado exitosamente.");
                } else {
                    System.out.println("La cancelación del vuelo ha sido cancelada.");
                }
            } else {
                System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
            }
        } else {
            System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
        }                    
                    break;
                case "HN016": break;
            }
        break;
                }
            }
        System.out.println(" ");
        System.out.println("====================================");
        System.out.println("   REGRESANDO AL MENÚ PRINCICPAL   ");
        System.out.println("====================================");
        System.out.println(" ");        
    break;
    case 2:
    System.out.println("\n");                
    System.out.println("····································");
    System.out.println("           DESPACHAR VUELO          ");
    System.out.println("····································");
        System.out.println("_______________________________________________");
        System.out.println("‖ • HN012 - "+origen_destino1+"          "+"• ‖");
        System.out.println("‖ • HN013 - "+origen_destino2+"               "+"• ‖");
        System.out.println("‖ • HN016 - "+origen_destino3+"     "+"• ‖");
        System.out.println("‖ • HN019 - "+origen_destino4+"                   "+"• ‖");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.print("Ingrese vuelo: ");
        String despacharRuta=leer.next().toUpperCase();
        if("HN012".equalsIgnoreCase(despacharRuta)){
            if(asientos_sps>0){
            System.out.println("___________________________________________________");
            System.out.println("     DESPACHANDO VUELO "+origen_destino1              );
            System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
            System.out.println("Se compraron "+asientos_sps+" boletos en este vuelo.");
            if(8-asientos_sps>=0){
                System.out.println("El MONTO TOTAL fue de: $."+(montoRuta_sps/24.65));
            }
            if((montoRuta_sps/24.65)>costoRuta_sps){
                System.out.println("La GANANCIA fue de: $."+((montoRuta_sps/24.65)-costoRuta_sps));
            }else{
                System.out.println("La PERDIDA fue de: $."+(costoRuta_sps-(montoRuta_sps/24.65))); 
            } 
            costoTotal_sps=costoRuta_sps+costoTotal_sps;
            silla_01="A1"; 
            silla_02="B1"; 
            silla_03="C1"; 
            silla_04="D1";
            silla_05="A2"; 
            silla_06="B2"; 
            silla_07="C2"; 
            silla_08="D2";
            silla01=true; 
            silla02=true; 
            silla03=true; 
            silla04=true;
            silla05=true; 
            silla06=true; 
            silla07=true; 
            silla08=true;                    

            asientos_sps=0;
            montoRuta_sps=0;
            }else if(asientos_sps==0){
                System.out.println("El MONTO TOTAL es de: $.0");
                System.out.println("El avión no puede despegar sin pasajeros.");
                System.out.println("");
                break;
            }
        }else if("HN013".equalsIgnoreCase(despacharRuta)){
            if(asientos_xpl>0){
            System.out.println("___________________________________________________");
            System.out.println("      DESPACHANDO VUELO "+origen_destino2);
            System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
            System.out.println("Se compraron "+asientos_xpl+" boletos en este vuelo.");
            if(16-asientos_xpl>=0){
                System.out.println("El MONTO TOTAL fue de: $."+(montoRuta_xpl/24.65));
            }
            if((montoRuta_xpl/24.65)>costoRuta_xpl){
                System.out.println("La GANANCIA fue de: $."+((montoRuta_xpl/24.65)-costoRuta_xpl));
            }else{
                System.out.println("La PERDIDA fue de: $."+(costoRuta_xpl-(montoRuta_xpl/24.65))); 
            } 
            costoTotal_xpl=costoRuta_xpl+costoTotal_xpl;
            silla_09="A1"; 
            silla_10="B1"; 
            silla_11="C1"; 
            silla_12="D1";
            silla_13="A2"; 
            silla_14="B2"; 
            silla_15="C2"; 
            silla_16="D2";
            silla_17="A3"; 
            silla_18="B3"; 
            silla_19="C3"; 
            silla_20="D3";
            silla_21="A4"; 
            silla_22="B4"; 
            silla_23="C4"; 
            silla_24="D4";
            silla09=true; 
            silla10=true; 
            silla11=true; 
            silla12=true;
            silla13=true; 
            silla14=true; 
            silla15=true; 
            silla16=true;
            silla17=true; 
            silla18=true; 
            silla19=true; 
            silla20=true;
            silla21=true; 
            silla22=true; 
            silla23=true; 
            silla24=true;            

            asientos_xpl=0;
            montoRuta_xpl=0;
            }else if(asientos_xpl==0){
                System.out.println("El MONTO TOTAL es de: $.0");
                System.out.println("El avión no puede despegar sin pasajeros.");
                System.out.println("");
                break;
            }            
        }else if("HN016".equalsIgnoreCase(despacharRuta)){

        }else if("HN019".equalsIgnoreCase(despacharRuta)){

        }else{
            System.out.println("EL NÚMERO DE VUELO INGRESADO NO EXISTE");
        }
        System.out.println("");
    break;

    case 3:
    int opcion2=0;
    while(opcion2!=4){                
    System.out.println("\n");          
    System.out.println("····································");
    System.out.println("               REPORTES             ");
    System.out.println("····································");
    System.out.println("¦      1) Estadisticas Generales   ¦");
    System.out.println("¦      2) Estadisticas por Ruta    ¦");
    System.out.println("¦      3) Listado de Pasajeros     ¦");
    System.out.println("¦   4) Regresar al Menú Principal  ¦");
    System.out.println("····································");
    System.out.print("Ingrese una opción (1/2/3/4): ");
    opcion2=leer.nextInt();  

    switch(opcion2){
    case 1: 
        System.out.println("»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»");
        System.out.println("          • ESTADISTICAS GENERALES •         ");
        System.out.println("«««««««««««««««««««««««««««««««««««««««««««««");
        System.out.println("_____________________________________________");
        System.out.println("| Rutas Disponibles: ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");

        System.out.println("_____________________________________________");
        System.out.println("| Cantidad de Boletos Históricos Vendidos: ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.println("| HN012: "+cantidad_pasajeros_sps+
                         "\n| HN013: "+cantidad_pasajeros_xpl+
                         "\n| HN016: "+
                         "\n| HN019: ");                
        System.out.println("_____________________________________________");
        System.out.println("| Monto Histórico Ingresado: ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.println("| HN012: $."+(montoTotal_sps/24.65)+
                         "\n| HN013: $."+(montoTotal_xpl/24.65)+
                         "\n| HN016: $."+
                         "\n| HN019: $.");
        System.out.println("_____________________________________________");
        System.out.println("| Costo Histórico Ingresado: ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.println("| HN012: $."+costoTotal_sps+
                         "\n| HN013: $."+costoTotal_xpl+
                         "\n| HN016: $."+
                         "\n| HN019: $.");                
        System.out.println("_____________________________________________");
        System.out.println("| Ruta MÁS Rentable: ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");

        System.out.println("»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»");
        break;
    case 2: 
        break;
    case 3: 
        System.out.println("»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»");
        System.out.println("           • LISTADO DE PASAJEROS •         ");
        System.out.println("«««««««««««««««««««««««««««««««««««««««««««««"); 
        System.out.println("\n");
        System.out.println("=============================================");
        System.out.println("          SAN PERDO SULA »»» ROATÁN          ");
        System.out.println("=============================================");
        System.out.println("N. ASIENTO - N. PASAJERO - N. IDENTIDAD - EDAD - ASIENTO");
        int index=0;
        while (index < cancelar.length()) {
            int nextIndex = cancelar.indexOf("\n", index);
            if (nextIndex == -1) {
                nextIndex = cancelar.length();
            }
            String linea = cancelar.substring(index, nextIndex);

            int espacioIndex = linea.indexOf(" * ");
            if (espacioIndex != -1) {
                String datosSinCodigo = linea.substring(espacioIndex + 3);
                System.out.println(datosSinCodigo);
            }
            index = nextIndex + 1;
        }

        System.out.println("Total Pasajeros: "+cantidad_pasajeros_sps);
        System.out.println("\n");
        System.out.println("=============================================");
        System.out.println("             COMAYAGUA »»» ROATÁN           ");
        System.out.println("=============================================");
        System.out.println("N. ASIENTO - N. PASAJERO - N. IDENTIDAD - EDAD - ASIENTO");
        int index1=0;
        while (index1 < cancelar1.length()) {
            int nextIndex1 = cancelar1.indexOf("\n", index1);
            if (nextIndex1 == -1) {
                nextIndex1 = cancelar1.length();
            }
            String linea1 = cancelar1.substring(index1, nextIndex1);

            int espacioIndex1 = linea1.indexOf(" * ");
            if (espacioIndex1 != -1) {
                String datosSinCodigo1 = linea1.substring(espacioIndex1 + 3);
                System.out.println(datosSinCodigo1);
            }
            index1 = nextIndex1 + 1;
        }

        System.out.println("Total Pasajeros: "+cantidad_pasajeros_xpl);        
        System.out.println("\n");
        System.out.println("=============================================");
        System.out.println("       TEGUCIGALPA »»» SAN PEDRO SULA          ");
        System.out.println("=============================================");
        System.out.println("\n");
        System.out.println("=============================================");
        System.out.println("               CEIBA »»» ROATÁN              ");
        System.out.println("=============================================");                
        break;
    /*
        System.out.println(cancelar);
        System.out.println("-------------------------");
        System.out.println(datosRuta012);
        System.out.println("-------------------------");
        System.out.println(montoRuta_sps);
        System.out.println("-------------------------");
        System.out.println(montoTotal_sps);*/
    case 4: break;
    default:
        System.out.println("» NÚMERO INVÁLIDO «");
        break;        


    }
    }
        System.out.println(" ");
        System.out.println("====================================");
        System.out.println("   REGRESANDO AL MENÚ PRINCICPAL   ");
        System.out.println("====================================");
        System.out.println(" ");        
    break;        



    }          
    }
    System.out.println("\n");
    System.out.println("····································");
    System.out.println("            CERRAR PROGRAMA         ");
    System.out.println("····································");
    System.out.println("\n»¡EL PROGRAMA SE HA CERRADO CON ÉXITO!«");

    }

    }