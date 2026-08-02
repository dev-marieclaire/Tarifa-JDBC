package Estacionamiento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import models.Connman;

public abstract class Vehiculo
{
    private Integer id;
    private String placa;
    private Integer horasEstacionado;
    private Character tipo;
    private iTarifa tarifa;

    public Vehiculo()
    {}

    public Vehiculo(String p, Integer h, iTarifa t)
    {
        placa = p;
        horasEstacionado = h;
        tarifa = t;
    }

    public Vehiculo(String p, Integer h, Character tipo, iTarifa t)
    {
        placa = p;
        horasEstacionado = h;
        this.tipo = tipo;
        tarifa = t;
    }

    public String toString()
    {
        String tipo = (this.tipo == 'A') ? "Auto" :
                     ((this.tipo == 'M') ? "Camion" : "Moto");

        return (id != 0) ?
        String.format(
            "ID: %d\n"
            + "placa: %s\n"
            + "horas: %d\n"
            + "tipo: %s\n",
            id, placa, horasEstacionado, tipo
        ) : String.format(
            "placa: %s\n"
            + "horas: %d\n"
            + "tipo: %s\n",
            placa, horasEstacionado, tipo
        );
    }

    public void display()
    { System.out.println(toString()); }

    public int save() throws Exception
    {
        try (Connection con = Connman.getConnection())
        {
            try (PreparedStatement statement = con.prepareStatement(
                "insert into Vehiculo(placa, horas, tipo) "
                + "values (?, ?, ?)",
                PreparedStatement.RETURN_GENERATED_KEYS
            ))
            {
                statement.setString(1, this.placa);
                statement.setInt(2, this.horasEstacionado);
                statement.setString(3, this.tipo.toString());

                int queryExecStatus = statement.executeUpdate();

                if (queryExecStatus > 0)
                {
                    ResultSet rs = statement.getGeneratedKeys();

                    if (rs.next()) this.id = rs.getInt(1);

                    return queryExecStatus;
                }

                return queryExecStatus;
            }
            catch (Exception e)
            {
                System.err.println("Erreur: " + e.getMessage());
            }
        }

        return 0;
    }

    public int edit(String placa, Integer horas, Character tipo) throws Exception
    {
        try (Connection con = Connman.getConnection())
        {
            PreparedStatement statement = con.prepareStatement(
                "update Alumno set "
                + "placa = ?, "
                + "horas = ?, "
                + "tipo = ?, "
                + "where placa = ?"
            );

            if (placa != null) statement.setString(1, placa);
            else statement.setString(2, this.placa);

            if (horas != null) statement.setInt(3, horas);
            else statement.setInt(3, this.horasEstacionado);

            if (tipo != null) statement.setString(4, tipo.toString());
            else statement.setString(4, this.tipo.toString());

            statement.setString(6, this.placa);

            int queryExecStatus = statement.executeUpdate();

            if (queryExecStatus > 0)
            {
                if (placa != null) this.placa = placa;
                if (horas != null) this.horasEstacionado = horas;
                if (tipo != null) this.tipo = tipo;

                return queryExecStatus;
            }
            
            return queryExecStatus;
        }
    }

    public int delete() throws Exception
    {
        try (Connection con = Connman.getConnection())
        {
            PreparedStatement statement = con.prepareStatement("delete from Vehiculo where id = ?");
            statement.setInt(1, this.id);
            return statement.executeUpdate();
        }
    }

    public String getPlaca()
    { return placa; }

    public Integer getHorasEstacionado()
    { return horasEstacionado; }

    public void setPlaca(String newPlaca)
    { placa = newPlaca; }

    public void setHorasEstacionado(Integer h)
    { horasEstacionado = h; }

    public iTarifa getTarifa()
    { return tarifa; }

    public void setTarifa(iTarifa t)
    { tarifa = t; }
}
