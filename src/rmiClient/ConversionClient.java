package rmiClient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.IConversion;

public class ConversionClient {
	public static void main(String[] args) {
		 try {
		 Registry LR = LocateRegistry.getRegistry(1099);

		 // Recherche de l'objet distant 
	     IConversion convert = (IConversion)LR.lookup("ConversionService");
		 // Appel de la méthode distante
		 double result = convert.convertirMontant(500);
		 System.out.println("Résultat de la conversion : " + result);
		 } catch (Exception e) {
		 e.printStackTrace();
		 }
		 }
}

