



package ar.com.unpaz.principal;


import java.util.List;
import ar.com.unpaz.model.*;
import ar.com.unpaz.repositorio.LecturaArchivo;


public class Main {
    public static void main(String[] args) {


        LecturaArchivo repo = new LecturaArchivo();
        List<CuentaCorriente> ListaDesdeArchivo = repo.leerArchivo();

        
        for (CuentaCorriente cc : ListaDesdeArchivo) {

            System.out.println("----DATOS DESDE EL ARCHIVO.----");
            System.out.println("Cliente: "+ cc.getTitular()); 
            System.out.println("Numero de Cuenta: "+ cc.getNumeroCuenta());
            System.out.println("Saldo: "+ cc.getSaldo());
            System.out.println("Limite de descuberto: "+ cc.getDescubierto());
            
        }




        
    }

}

