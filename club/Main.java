package club;

import java.util.Scanner;
import club.Socio.Tipo;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op = 0;
        Club c = new Club();

        do {
            System.out.println("\n--- MENÚ DEL CLUB SOCIAL ---");
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio.");
            System.out.println("5. Aumentar fondos de la cuenta de un socio.");
            System.out.println("6. Eliminar una persona autorizada.");
            System.out.println("7. Salir.");
            System.out.print("Ingrese una opcion: ");

            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese un número válido.");
                continue;
            }

            switch (op) {
                case 1: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Nombre del socio: ");
                        String nombre = sc.nextLine();
                        System.out.print("Tipo de subscripción (VIP/REGULAR): ");
                        String tipoStr = sc.nextLine().toUpperCase();

                        Tipo tipo = Tipo.valueOf(tipoStr);
                        c.afiliarSocio(cedula, nombre, tipo);
                        System.out.println("Socio afiliado exitosamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: Tipo de suscripción no válido. Use VIP o REGULAR.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 2: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Nombre de la persona a autorizar: ");
                        String nombreAut = sc.nextLine();

                        c.agregarAutorizadoSocio(cedula, nombreAut);
                        System.out.println("Autorizado registrado exitosamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 3: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.nextLine();

                        System.out.println("Facturas pendientes:");
                        int i = 0;
                        for (Factura f : c.darFacturasSocio(cedula)) {
                            System.out.println(i + ". " + f.toString());
                            i++;
                        }

                        System.out.print("Ingrese el índice de la factura a pagar: ");
                        int indice = Integer.parseInt(sc.nextLine());

                        c.pagarFacturaSocio(cedula, indice);
                        System.out.println("Factura pagada exitosamente.");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: El índice debe ser un número entero.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 4: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Nombre del cliente (Socio o Autorizado): ");
                        String nombre = sc.nextLine();
                        System.out.print("Concepto del consumo: ");
                        String concepto = sc.nextLine();
                        System.out.print("Valor del consumo: ");
                        double valor = Double.parseDouble(sc.nextLine());

                        c.registrarConsumo(cedula, nombre, concepto, valor);
                        System.out.println("Consumo registrado exitosamente.");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: El valor debe ser un número.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 5: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Valor a aumentar: ");
                        double valor = Double.parseDouble(sc.nextLine());

                        c.aumentarFondosSocio(cedula, valor);
                        System.out.println("Fondos aumentados exitosamente.");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: El valor debe ser numérico.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 6: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Nombre del autorizado a eliminar: ");
                        String nombreAut = sc.nextLine();

                        c.eliminarAutorizadoSocio(cedula, nombreAut);
                        System.out.println("Autorizado eliminado exitosamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 7: {
                    System.out.println("¡Gracias por utilizar el sistema del Club Social!");
                } break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while(op != 7);
        sc.close();
    }
}