public class Destino {
    private String destino;

    public Destino(String Destino){
        setDestino(Destino);
    }

    public void setDestino(String des){destino = des;}
    public String getDestino(){return destino;}



    @Override
    public String toString() {
       
        return getDestino();
    }


    
}
