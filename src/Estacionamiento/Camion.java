package Estacionamiento;

public class Camion extends Vehiculo
{
    public Camion(String p, Integer h)
    { super(p, h, 'C', (iTarifa) new TarifaCamion()); }

    public Double calcularCostoEstacionamiento()
    { return (Double) (super.getTarifa().calcular(super.getHorasEstacionado())); }
}
