package models;

public class Camion extends Vehiculo
{
    private Boolean piso;

    Camion(String p, Integer h)
    { super(p, h, (iTarifa) new TarifaCamion()); }

    public Double calcularCostoEstacionamiento()
    { return (Double) (super.getTarifa().calcular(super.getHorasEstacionado())); }
}
