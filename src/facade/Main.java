package facade;

import model.Cliente;

public class Main {
 public static void main(String[] args) {

     ViagemFacade facade = new ViagemFacade();

     
     Cliente cliente1 = new Cliente("João", "joao@email.com");
     facade.reservarViagem(cliente1, "Recife");

     System.out.println();

     
     Cliente cliente2 = new Cliente("Maria", "maria@email.com");
     facade.reservarViagem(cliente2, "São Paulo");
 }
}
