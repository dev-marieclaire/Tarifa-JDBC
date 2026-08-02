import java.util.ArrayList;

import Estacionamiento.Estacionamiento;
import Estacionamiento.Vehiculo;
import Estacionamiento.Auto;
import Estacionamiento.Camion;
import Estacionamiento.Moto;
import models.UI;

void main ()
{
    try {
        Estacionamiento.refresh_list();
        ArrayList<Vehiculo> v = new ArrayList<>();

        v.add(new Auto("VAMOS67", 8));
        v.add(new Camion("SOY-GACHO", 4));
        v.add(new Moto("NOVAMOS68", 2));

        Estacionamiento.bulk_add(v);
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
    UI.menu();
}
