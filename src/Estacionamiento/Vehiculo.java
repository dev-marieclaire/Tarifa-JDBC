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
    private Double cantidad;

    public Vehiculo()
    {}

    public Vehiculo(String p, Integer h, iTarifa t)
    {
        placa = p;
        horasEstacionado = h;
        tarifa = t;
        cantidad = tarifa.calcular(horasEstacionado);
    }

    public Vehiculo(String p, Integer h, Character tipo, iTarifa t)
    {
        placa = p;
        horasEstacionado = h;
        this.tipo = tipo;
        tarifa = t;
        cantidad = tarifa.calcular(horasEstacionado);
    }

    public String toString()
    {
        String tipo = (this.tipo == 'A') ? "Auto" :
                     ((this.tipo == 'M') ? "Camion" : "Moto");

        return (id != null) ?
        String.format(
            "ID: %d\n"
            + "placa: %s\n"
            + "horas: %d\n"
            + "tipo: %s\n"
            + "tarifa: %f",
            id, placa, horasEstacionado, tipo, tarifa.calcular(horasEstacionado)
        ) : String.format(
            "placa: %s\n"
            + "horas: %d\n"
            + "tipo: %s\n"
            + "tarifa: %f",
            placa, horasEstacionado, tipo, tarifa.calcular(horasEstacionado)
        );
    }

    public void display()
    { System.out.println(toString()); }

    public int save() throws Exception
    {
        try (Connection con = Connman.getConnection())
        {
            try (PreparedStatement statement = con.prepareStatement(
                "insert into Vehiculo(placa, horas, tipo, tarifa) "
                + "values (?, ?, ?, ?)",
                PreparedStatement.RETURN_GENERATED_KEYS
            ))
            {
                statement.setString(1, this.placa);
                statement.setInt(2, this.horasEstacionado);
                statement.setString(3, this.tipo.toString());
                statement.setDouble(4, tarifa.calcular(horasEstacionado));

                int queryExecStatus = statement.executeUpdate();

                if (queryExecStatus > 0)
                {
                    ResultSet rs = statement.getGeneratedKeys();

                    if (rs.next()) this.id = rs.getInt(1);

                    rs.close();
                }

                con.close();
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
                "update Vehiculo set "
                + "placa = ?, "
                + "horas = ?, "
                + "tipo = ?, "
                + "where placa = ?"
            );

            if (placa != null) statement.setString(1, placa);
            else statement.setString(1, this.placa);

            if (horas != null)
            {
                statement.setInt(2, horas);
                statement.setDouble(4, tarifa.calcular(horasEstacionado));
            }
            else
            {
                statement.setInt(2, this.horasEstacionado);
                statement.setDouble(4, cantidad);
            }

            if (tipo != null) statement.setString(3, tipo.toString());
            else statement.setString(3, this.tipo.toString());

            statement.setString(4, this.placa);

            int queryExecStatus = statement.executeUpdate();

            if (queryExecStatus > 0)
            {
                if (placa != null) this.placa = placa;
                if (horas != null)
                    this.cantidad = tarifa.calcular(this.horasEstacionado = horas);
                if (tipo != null) this.tipo = tipo;
            }
            
            con.close();
            return queryExecStatus;
        }
    }

    public int delete() throws Exception
    {
        try (Connection con = Connman.getConnection())
        {
            PreparedStatement statement = con.prepareStatement("delete from Vehiculo where id = ?");
            statement.setInt(1, this.id);
            int queryExecStatus = statement.executeUpdate();
            con.close();
            return queryExecStatus;
        }
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Integer getHorasEstacionado() {
        return horasEstacionado;
    }

    public void setHorasEstacionado(Integer horasEstacionado) {
        this.horasEstacionado = horasEstacionado;
    }

    public Character getTipo() {
        return tipo;
    }

    public void setTipo(Character tipo) {
        this.tipo = tipo;
    }

    public iTarifa getTarifa() {
        return tarifa;
    }

    public void setTarifa(iTarifa tarifa) {
        this.tarifa = tarifa;
    }
}
