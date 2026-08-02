package Estacionamiento;
import java.util.ArrayList;

public class Estacionamiento
{
    public static ArrayList<Vehiculo> Lista = new ArrayList<>();

    public static void display()
    { for (Vehiculo vehiculo : Lista) vehiculo.display(); }

    public static void remove(String placa)
    { Lista.removeIf(v -> v.getPlaca().equals(placa)); }
}
