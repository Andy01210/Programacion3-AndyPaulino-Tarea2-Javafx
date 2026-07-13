public class Paquete {

    private int Codigo;
    private String NombreDestinatario;
    private double Peso;
    private Destino destino;

    public Paquete(int codigo, String NombreDest, double peso, Destino destino){
        setCodigo(codigo);
        setNombreDestinatario(NombreDest);
        setPeso(peso);
        setDestino(destino);
    }

    public void setCodigo(int codigo){Codigo = codigo;}
    public void setNombreDestinatario(String NombreDest){NombreDestinatario = NombreDest;}
    public void setPeso(double peso){Peso = peso;}
    public void setDestino(Destino destino){this.destino = destino;}

    public int getCodigo(){return Codigo;}
    public String getNombreDestino(){return NombreDestinatario;}
    public double getPeso(){return Peso;}
    public Destino getDestino(){return destino;}
    public String getDestinoNombre(){return destino.getDestino();}

    
}
