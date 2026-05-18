import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ConversorMonedas conversor = new ConversorMonedas();


        try {
            System.out.print("Ingrese moneda origen: ");
            String origen = sc.nextLine();

            System.out.print("Ingrese moneda destino: ");
            String destino = sc.nextLine();

            System.out.print("Ingrese cantidad: ");
            String textoCantidad = sc.nextLine();

            double cantidad = Double.parseDouble(textoCantidad);

            double resultado = conversor.convertir(origen,destino, cantidad);
            System.out.println("Resultado: " + String.format("%.2f", resultado));
        }


        catch (NumberFormatException e) {
            System.out.println(
                    "Debe ingresar una cantidad válida");
        }


        catch (MonedaNoSoportadaException e) {
            System.out.println(e.getMessage());
        }
    }
}
