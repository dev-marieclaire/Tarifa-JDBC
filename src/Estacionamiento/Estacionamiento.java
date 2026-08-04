package Estacionamiento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import models.Connman;
import models.UI;

public class Estacionamiento
{
    public static ArrayList<Vehiculo> Lista = new ArrayList<>();

    public static void add_to_list(Vehiculo vehiculo)
    { Lista.add(vehiculo); }

    public static boolean exists_in_list(int id)
    { return Lista.stream().anyMatch(v -> v.getId() == id); }

    public static boolean placa_exists_in_list(String placa)
    { return Lista.stream().anyMatch(v -> v.getPlaca().equals(placa)); }

    public static void display_from_list()
    {
        if (Lista.size() > 0)
            for (Vehiculo vehiculo : Lista)
                vehiculo.display();
    }

    public static void refresh_list() throws Exception
    { Lista = get_data(); }

    public static void display() throws Exception
    {
        refresh_list();
        display_from_list();
    }

    public static boolean exists(int ID, boolean force_db) throws Exception
    {
        if (exists_in_list(ID) && !force_db)
            return true;

        try
        {
            refresh_list();
            return exists_in_list(ID);
        }
        catch (Exception e)
        { System.out.println("Error: " + e.getMessage()); }
        return false;
    }

    public static boolean placa_exists(String placa, boolean force_db)
    {
        if (placa_exists_in_list(placa) && !force_db) return true;

        try
        {
            refresh_list();
            return placa_exists_in_list(placa);
        }
        catch (Exception e)
        { System.out.println("Error: " + e.getMessage()); }

        return false;
    }

    public static void add(Vehiculo vehiculo) throws Exception
    {
        if (!placa_exists(vehiculo.getPlaca(), false))
        {
            if (vehiculo.save() > 0)
            {
                add_to_list(vehiculo);
                System.out.println("## Mensaje ##\nEnhorabuena, el vehiculo ha sido creado.\n");
            }
            else System.out.println("!! Mensaje !!\nNo se agregó ningún objeto. En caso de ser un error, intente de nuevo.\n");
        }
        else System.out.println("El vehiculo ya existe.");
    }

    public static void bulk_add(ArrayList<Vehiculo> vehiculos) throws Exception
    {
        if (vehiculos.size() > 0)
            for (Vehiculo vehiculo : vehiculos)
                add(vehiculo);
        else System.out.println("La lista está vacía.");
        UI.drawLine(64, '-');
        System.out.println();
    }

    public static void create()
    {
        Vehiculo v = UI.promptVehiculo();
        add_to_list(v);
    }

    public static boolean edit_vehiculo(int ID) throws Exception
    {
        boolean status = false;

        if (exists(ID, false))
        {
            Vehiculo cambios = UI.promptVehiculo();

            for (Vehiculo vehiculo : Lista)
            {
                if (vehiculo.getId() == ID)
                {
                    int queryStatus = vehiculo.edit(
                        cambios.getPlaca(),
                        cambios.getHorasEstacionado(),
                        cambios.getTipo()
                    );

                    if (queryStatus > 0) status = true;
                    break;
                }
            }

            if (cambios == null) System.out.println("!! Mensaje !!\nNo se pudo modificar al vehiculo. Intente de nuevo.\n");
        }
        
        if (status == true) System.out.println("## Mensaje ##\nEnhorabuena, el vehiculo ha sido editado.\n");
        else System.out.println("!! Mensaje !!\nEl vehiculo no existe.\n");
        return status;
    }

    public static boolean remove(int ID) throws Exception
    {
        boolean status = false;

        if (exists(ID, false))
        {
            System.out.println("!! Mensaje !!\nEl vehiculo no existe.\n");
            return false;
        }

        for (Vehiculo vehiculo : Lista)
        {
            if (vehiculo.getId() == ID)
            {
                if (vehiculo.delete() > 0)
                {
                    Lista.remove(vehiculo);
                        status = true;
                }
            }

            if (status) break;

            if (status == true)
            {
                System.out.println("## Mensaje ##\nEl vehiculo se removió exitosamente.");
                return status;
            }
        }

        return status;
    }

    public static int erase() throws SQLException
    {
        try (Connection con = Connman.getConnection())
        {
            PreparedStatement statement = con.prepareStatement("delete from Vehiculo");
            int queryExecStatus = statement.executeUpdate();
            con.close();
            return queryExecStatus;
        }
    }

    public static ArrayList<Vehiculo> get_data() throws Exception
    {
        try (Connection con = Connman.getConnection())
        {
            PreparedStatement statement = con.prepareStatement("select * from Vehiculo");

            ArrayList<Vehiculo> vehiculos = new ArrayList<>();

            try (ResultSet rs = statement.executeQuery())
            {
                while (rs.next())
                {
                    Vehiculo v = null;

                    if (rs.getString("tipo").equals("A")) v = new Auto(rs.getString("placa"), rs.getInt("horas"));
                    else if (rs.getString("tipo").equals("C")) v = new Camion(rs.getString("placa"), rs.getInt("horas"));
                    else v = new Moto(rs.getString("placa"), rs.getInt("horas"));

                    v.setId(rs.getInt("id"));

                    vehiculos.add(v);
                }

                rs.close();
            }
            catch (Exception e)
            { System.out.println("No se pudo seleccionar la información: " + e.toString()); }

            con.close();
            return vehiculos;
        }
    }

    public static ArrayList<Estadisticas> get_stats() throws Exception
    {
        try (Connection con = Connman.getConnection())
        {
            PreparedStatement statement = con.prepareStatement("select tipo,COUNT(id) as total from Vehiculo group by tipo");

            ArrayList<Estadisticas> estadisticas = new ArrayList<>();

            try (ResultSet rs = statement.executeQuery())
            {
                while (rs.next())
                {
                    Estadisticas e = new Estadisticas(rs.getString("tipo").charAt(0), rs.getInt("total"));
                    estadisticas.add(e);
                }

                rs.close();
            }
            catch (Exception e)
            { System.out.println("No se pudo seleccionar la información: " + e.toString()); }

            con.close();
            return estadisticas;
        }
    }

    public static void display_stats() throws Exception
    {
        ArrayList<Estadisticas> estadisticas = get_stats();
        if (estadisticas.size() > 0)
            for (Estadisticas e : estadisticas) e.display();
        else System.out.println("La lista debe contener datos.");
        UI.drawLine(64, '-');
        System.out.println();
    }
}
