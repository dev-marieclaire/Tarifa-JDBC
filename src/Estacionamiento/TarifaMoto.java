package Estacionamiento;

public class TarifaMoto implements iTarifa
{
    private Double monto = 1.0;

    TarifaMoto()
    {}

    @Override
    public Double calcular(int h)
    { return (Double) (h * monto); }
}
