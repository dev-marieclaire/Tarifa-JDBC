package Estacionamiento;

public class Moto extends Vehiculo
{
    public Moto(String p, Integer h)
    { super(p, h, 'M',(iTarifa) new TarifaMoto()); }

    public Double calcularCostoEstacionamiento()
    { return (Double) (super.getTarifa().calcular(super.getHorasEstacionado())); }
}
