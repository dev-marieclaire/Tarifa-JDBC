package models;

public class Moto extends Vehiculo
{
    Moto(String p, Integer h)
    { super(p, h, (iTarifa) new TarifaMoto()); }

    public Double calcularCostoEstacionamiento()
    { return (Double) (super.getTarifa().calcular(super.getHorasEstacionado())); }
}
