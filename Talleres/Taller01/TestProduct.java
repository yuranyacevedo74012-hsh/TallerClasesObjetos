package Talleres.Taller01;

public class TestProduct {

    public static void main(String[] args) {

        Product product = new Product();

        System.out.println("Nombre inicial: " + product.getName());
        System.out.println("Precio inicial: " + product.getPrice());
        System.out.println("Cantidad disponible inicial: " + product.getStock());

        System.out.println();

        boolean resultName = product.setName("Laptop");
        System.out.println("Modificacion de nombre: " + resultName);
        System.out.println("Nombre: " + product.getName());

        boolean resultPrice = product.setPrice(-20);
        System.out.println("Modificacion de precio: " + resultPrice);
        System.out.println("Precio: " + product.getPrice());

        boolean resultStock = product.setStock(10);
        System.out.println("Modificacion de cantidad disponible: " + resultStock);
        System.out.println("Cantidad disponible: " + product.getStock());

        System.out.println();

    }
}
