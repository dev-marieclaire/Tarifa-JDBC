package models;

public abstract class Vehiculo
{
    private String placa;
    private Integer horasEstacionado;
    private iTarifa tarifa;

    Vehiculo()
    {}

    protected Vehiculo(String p, Integer h, iTarifa t)
    {
        placa = p;
        horasEstacionado = h;
        tarifa = t;
    }

    public String getPlaca()
    { return placa; }

    public Integer getHorasEstacionado()
    { return horasEstacionado; }

    public void setPlaca(String newPlaca)
    { placa = newPlaca; }

    public void setHorasEstacionado(Integer h)
    { horasEstacionado = h; }

    public iTarifa getTarifa()
    {
        return tarifa;
    }

    public void setTarifa(iTarifa t)
    {
        tarifa = t;
    }
}