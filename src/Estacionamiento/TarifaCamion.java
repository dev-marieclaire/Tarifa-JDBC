package Estacionamiento;

public class TarifaCamion implements iTarifa
{
    private Double monto = 4.0;

    TarifaCamion()
    {}

    public Double calcular(int h)
    { return (Double) (h * monto)+5; }
}
