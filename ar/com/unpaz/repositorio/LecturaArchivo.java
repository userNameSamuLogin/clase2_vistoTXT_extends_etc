


package ar.com.unpaz.repositorio;



import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


import java.util.ArrayList;
import java.util.List;
import ar.com.unpaz.model.CuentaCorriente;


public class LecturaArchivo {
    public List<CuentaCorriente> leerArchivo() {

        List<CuentaCorriente> cuentasCorrientes = new ArrayList<CuentaCorriente>();

        File sfile = new File("cuenta.txt");

        try {

            FileReader sFileReader = new FileReader(sfile);
            BufferedReader buffer = new BufferedReader(sFileReader);
            String linea = "";

            while ((linea = buffer.readLine()) != null) {
                String [] array = linea.split(",");

                CuentaCorriente cc = new CuentaCorriente();
                cc.setTitular(array[0].trim());
                cc.setNumeroCuenta(array[1].trim());
                cc.setSaldo(Double.parseDouble(array[2].trim()));
                cc.setDescubierto(array[3].trim());

                cuentasCorrientes.add(cc);


            }
            buffer.close();
        
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return cuentasCorrientes;


    }
}