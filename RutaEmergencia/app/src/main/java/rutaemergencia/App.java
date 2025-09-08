package rutaemergencia;


import java.util.LinkedList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import rutaemergencia.Model.Accidente;
import rutaemergencia.Model.Ambulancia;
import rutaemergencia.Model.PlanoCartesiano;

import rutaemergencia.Util.PerformanceMonitor;


public class App {

    private static final Logger logger = LogManager.getLogger(App.class.getName());
    private static final Logger loggerTiempos = LogManager.getLogger("tiempos");
    public static void main(String[] args) {


        try {

            logger.info("===========|Iniciando simulación de asignación de ambulancias|=============");

            PerformanceMonitor monitor = new PerformanceMonitor("Simulación Asignación Ambulancias");
            long tiempoInicio = System.currentTimeMillis();

            monitor.inicio();

            List<Ambulancia> listAmb = new LinkedList<>();
            Ambulancia amb;

            List<Accidente> listAcc = new LinkedList<>();
            Accidente acc;

            PlanoCartesiano plano = new PlanoCartesiano((short)40, (short)40);

            int randomAmbulancia = (int)(Math.random() * (10 - 2 + 1)) + 2;
            int randomAccidentes = (int)(Math.random() * (10 - 4 + 1)) + 4;

            //int randomAmbulancia = 5;
            //int randomAccidentes = 10;


            for(int i = 1; i <= randomAmbulancia; i++){
            
                amb = new Ambulancia("" + i, plano);

                listAmb.add(amb);

            }
            
            for(int w =1 ; w <= randomAccidentes; w++){

                acc = new Accidente("" + w, plano);

                listAcc.add(acc);

            }
      
        // Buscar la ambulancia más cercana
            float distancia;
            for (Accidente accidente : listAcc) {
                Ambulancia masCercana = null;
                float menorDistancia = 0;
                
                // accPlanox = (short) (tamanoPlano - (accidente.getX()));
                // accPlanoy = (short)(tamanoPlano - accidente.getY());

                for (int i = 0; i < listAmb.size(); i++) {

                    // amPlanoX = (short) (tamanoPlano - ambulancia.getX());
                    // amPlanoY = (short) (tamanoPlano - ambulancia.getY());
                    //Evaluar distancia actual
                    //Si distancia actual esta vacio, asignar valor de "d"
                    //Comparar si actual es menor que distancia d

                    //Generar un taller nivel x siguiendo el siguiente orden W, siguiendo los temas Y, y la respuesta debe de entregarse en Z forma (tabla,distribucion,archivo txt, json)
                    distancia = listAmb.get(i).uniDistancia(accidente.getX(), accidente.getY());
                    //System.out.println(distancia);
                    if(menorDistancia == 0){
                        menorDistancia = distancia;
                    }
                    
                    if (distancia <= menorDistancia) {
                        menorDistancia = distancia;
                        masCercana = listAmb.get(i);
                    }
                }

                if (masCercana != null) {
                    distancia = masCercana.uniDistancia(accidente.getX(), accidente.getY());
                    masCercana.sumarRecorrido((short) distancia);
                    masCercana.moverA((short)accidente.getX(), (short)accidente.getY());
                    
                }


            }
            logger.info("Recorridos finales de las ambulancias:");
            for (Ambulancia ambulancia : listAmb) {
                ambulancia.finalizarRecorrido(); // Para agregar "|=|" al final del recorrido
                System.out.println(ambulancia.getRecorrido());
                logger.info(ambulancia.getRecorrido());
            }

            long tiempoFin = System.currentTimeMillis();
            long tiempoTotal = tiempoFin - tiempoInicio;

            loggerTiempos.info("Tiempo total de simulación (ms): " + tiempoTotal);
            logger.info("==============|Final de la simulacion|============");

        
            

        } catch (Exception e) {
            System.out.println("Error en el sistema: " + e.getMessage() + e);
            logger.error("Error en la simulación de ambulancias: " + e.getMessage(), e);
        }


        
    }
}
