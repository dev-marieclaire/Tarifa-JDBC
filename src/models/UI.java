package models;
import java.util.Scanner;

import Estacionamiento.Auto;
import Estacionamiento.Camion;
import Estacionamiento.Estacionamiento;
import Estacionamiento.Moto;
import Estacionamiento.Vehiculo;

public class UI
{
    private static String option = new String();
    private static String prompt = ">> ";
    private static Scanner clavier = new Scanner(System.in);

    public static String promptString(String text)
    {
        System.out.print(text + "\n" + prompt);
        return clavier.next();
    }

    public static String promptStringLine(String text)
    {
        System.out.print(text + "\n" + prompt);
        return clavier.nextLine();
    }

    public static Character promptChar(String text)
    {
        System.out.print(text + "\n" + prompt);
        return clavier.next().charAt(0);
    }

    public static Integer promptInteger(String text)
    {
        System.out.print(text + "\n" + prompt);
        return clavier.nextInt();
    }

    public static Double promptDouble(String text)
    {
        System.out.print(text + "\n" + prompt);
        return clavier.nextDouble();
    }

    public static Vehiculo promptVehiculo()
    {
        Character confirmation;

        Vehiculo v = null;

        do
        {
            String placa;
            do {
                placa = UI.promptStringLine("Introduce la placa del vehiculo.");
            } while (placa.length() <= 0);

            int horas;
            do {
                horas = UI.promptInteger("Introduce las cantidad de horas en las que el vehiculo estuvo estacionado.");
            } while (horas <= 0);

            Character tipo;
            do {
                tipo = UI.promptChar("Introduce tipo de vehiculo, [A]utomóvil, [C]amion [M]oto.");
                tipo = Character.toUpperCase(tipo);
            } while (!tipo.equals('A') && !tipo.equals('C') && !tipo.equals('M'));

            if (tipo.equals('A')) v = new Auto(placa, horas);
            else if (tipo.equals('C')) v = new Camion(placa, horas);
            else v = new Moto(placa, horas);

            System.out.println(v.toString());
                            
            confirmation = UI.promptChar("¿Desea efectuar los cambios? (S/N)");
        } while (Character.toUpperCase(confirmation) != 'S');

        return v;
    }

    public static void drawLine(int length, char character)
    {
        for (int i = 0; i < length; i++)
            System.out.print(character);
    }

    public static void menu()
    {
        do
        {
            try
            {
                option = promptString("Introduce una opcion:\n0) Salir.\n1) Mostrar catálogo.\n2) Añadir vehiculo.\n3) Editar un vehiculo.\n4) Remover un vehiculo.\n5) Ver estadísticas.");
                switch (option) {
                    case "0":
                        System.out.println("Hasta luego !");
                        break;
                    
                    case "1":
                        Estacionamiento.display();
                        break;
                
                    case "2":
                        Estacionamiento.create();
                        break;

                    case "3":
                        Estacionamiento.display();
                        int id = promptInteger("Introduce el ID del vehiculo:");

                        Estacionamiento.edit_vehiculo(id);
                        break;
                    
                    case "4":
                        Estacionamiento.display();
                        id = promptInteger("Introduce el ID del vehiculo:");

                        Estacionamiento.remove(id);
                        break;
                    
                    case "5":
                        Estacionamiento.display_stats();
                        break;
                    
                    default:
                        System.out.println("Error: opción inválida. Vuelve a intentar.");
                        break;
                }
            }
            catch(Exception e)
            { System.out.println("Error: " + e.getMessage()); }
        } while (!option.equals("0"));
    }
}
