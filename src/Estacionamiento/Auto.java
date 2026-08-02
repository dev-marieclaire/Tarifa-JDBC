package Estacionamiento;

public class Auto extends Vehiculo
{
    public Auto(String p, Integer h)
    { super(p, h, 'A', (iTarifa) new TarifaAuto()); }

    public Double calcularCostoEstacionamiento()
    { return (Double) (super.getTarifa().calcular(super.getHorasEstacionado())); }
}
