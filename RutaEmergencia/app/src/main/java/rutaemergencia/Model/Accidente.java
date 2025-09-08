package rutaemergencia.Model;

public class Accidente {

    private String numAcc;
    private short cordX;
    private short cordY;

    public Accidente(String numAcc, PlanoCartesiano plano){
        //this.cantidad = (short) (Math.random() * (8 - 4 +1 ) + 4);
        this.numAcc = numAcc;
        this.cordX = (short) (Math.random() * (plano.getMaxCordY() - 1 +1 ) + 1);
        this.cordY = (short) (Math.random() * (plano.getMaxCordX() - 1 +1 ) + 1);
    }
    public short getX(){
        return cordX;
    }
    public short getY(){
        return cordY;
    }
    @Override
    public String toString(){
        return "Accidente numero: " + numAcc + "\n"
        + "Coordenadas: X:" + cordX + " Y: " + cordY;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; 
        if (!(o instanceof Accidente)) return false; 
        Accidente a = (Accidente) o;
        return this.numAcc == a.numAcc && this.cordX == a.cordX && this.cordY == a.cordY; 
    }
    
   

}
