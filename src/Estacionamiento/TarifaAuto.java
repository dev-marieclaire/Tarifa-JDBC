package Estacionamiento;

public class TarifaAuto implements iTarifa
{
    private Double monto = 2.0;

    TarifaAuto()
    {}

    @Override
    public Double calcular(int h)
    { return (Double) (h * monto); }
}
