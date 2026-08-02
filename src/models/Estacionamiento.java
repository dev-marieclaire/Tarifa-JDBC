package models;
import java.util.ArrayList; 

public class Estacionamiento
{
    public static ArrayList<Auto> Autos = new ArrayList<Auto>();
    public static ArrayList<Moto> Motos = new ArrayList<Moto>();
    public static ArrayList<Camion> Camiones = new ArrayList<Camion>();

    public static void getDatosAuto(Auto a)
    {
        System.out.println("Placa:" + a.getPlaca());
        System.out.println("Horas estacionado: " + a.getHorasEstacionado());
        System.out.println("Total de tarifa: " + a.calcularCostoEstacionamiento());
    }

    public static void getDatosAutos(ArrayList<Auto> LA)
    {
        int i = 0;
        if (LA.size() > 0)
        {
            for (Auto a : LA)
            {
                System.out.println("ID: " + i++);
                getDatosAuto(a);
            }
        }
        else
        {
            System.out.println("El historial se encuentra vacio. Intente mas tarde.");
        }
    }

    public static void getDatosMoto(Moto m)
    {
        System.out.println("Placa:" + m.getPlaca());
        System.out.println("Horas estacionado: " + m.getHorasEstacionado());
        System.out.println("Total de tarifa: " + m.calcularCostoEstacionamiento());
    }

    public static void getDatosMotos(ArrayList<Moto> LM)
    {
        int i = 0;
        if (LM.size() > 0)
        {
            for (Moto m : LM)
            {
                System.out.println("ID: " + i++);
                getDatosMoto(m);
            }
        }
        else
        {
            System.out.println("El historial se encuentra vacio. Intente mas tarde.");
        }
    }

    public static void getDatosCamion(Camion c)
    {
        System.out.println("Placa:" + c.getPlaca());
        System.out.println("Horas estacionado: " + c.getHorasEstacionado());
        System.out.println("Total de tarifa: " + c.calcularCostoEstacionamiento());
    }

    public static void getDatosCamiones(ArrayList<Camion> LC)
    {
        int i = 0;
        if (LC.size() > 0)
        {
            for (Camion c : LC)
            {
                System.out.println("ID: " + i++);
                getDatosCamion(c);
            }
        }
        else
        {
            System.out.println("El historial se encuentra vacio. Intente mas tarde.");
        }
    }
}