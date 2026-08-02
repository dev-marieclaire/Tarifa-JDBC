package models;

public class Auto extends Vehiculo
{
    Auto(String p, Integer h)
    { super(p, h, (iTarifa) new TarifaAuto()); }

    public Double calcularCostoEstacionamiento()
    { return (Double) (super.getTarifa().calcular(super.getHorasEstacionado())); }
}