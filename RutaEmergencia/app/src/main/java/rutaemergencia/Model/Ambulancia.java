package rutaemergencia.Model;

import java.util.LinkedList;
import java.util.List;

public class Ambulancia {
    
    private String numeroAmb;
    private short cordX;
    private short cordY;
    private short distancia;
    private short atendidos = 0;
    private String recorrido = "";
    

    public Ambulancia(String numeroAmb, PlanoCartesiano plano){
        //this.cantidad = (short) (Math.random() * (5 - 2 +1 ) + 2);
        this.numeroAmb = numeroAmb;
        this.cordX = (short) (Math.random() * (plano.getMaxCordX() - 1 +1 ) + 1);
        this.cordY = (short) (Math.random() * (plano.getMaxCordY() - 1 +1 ) + 1);
    }

    public void moverA(short x, short y){
        this.cordX = x;
        this.cordY = y;

    }
    public String getNumeroAmb() {
        return numeroAmb;
    }

    public short getX(){
        return cordX;
    }
    public short getY(){
        return cordY;
    }

    public float uniDistancia(float x1, float y1){
        float x = x1 - cordX;
        float y = y1 - cordY;
        float z = (float) (Math.sqrt((x * x) + (y*y)));
        return z;
    }

    public void sumarRecorrido(short distancia) {
    for (int i = 0; i < distancia; i++) {
        recorrido += "_";
    }
    recorrido += "°";
    atendidos++;
}
    public String getRecorrido() {
        return recorrido;
    }

    public void finalizarRecorrido() {
    recorrido += "|=| //Ambulancia #" + this.numeroAmb + "|| Numero atendidos:" + this.atendidos +"\n";
    }

    public short disRecorrida(short disRecorrida){
        distancia += disRecorrida;
        return distancia;
    }

    public short getDistancia(){
        return distancia;
    }


    @Override
    public String toString(){
        return "Ambulancia numero:  " + numeroAmb + "  \n"
        + "Coordenadas: X:" + cordX + " Y: " + cordY;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; 
        if (!(o instanceof Ambulancia)) return false; 
        Ambulancia a = (Ambulancia) o;
        return this.numeroAmb == a.numeroAmb && this.cordX == a.cordX && this.cordY == a.cordY; 
    }

     

}
