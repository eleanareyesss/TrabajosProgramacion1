package programacion1_parcial2;

public class FuncionesRecursivas {
    public static void main(String[] args) {
        int n = 5;
        int resultado = sumarNumerosFor(n);
        System.out.println("La suma de los números de 1 hasta " + n + " es: " + resultado);
        
    }

    public static int sumarNumerosFor(int n) {
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            suma += i;
        }
        return suma;
    }

//RECURSIVIDAD UP
    public int sumados(int n){
        if (n>=1)
            return sumados(n-1)+n;
        return 0;
    }
//RECURSIVIDAD DOWN
    public int sumar(int n, int acumulativo){
        if(n>=1)
            return sumar(n - 1, acumulativo + n);
        return acumulativo;
    }
}