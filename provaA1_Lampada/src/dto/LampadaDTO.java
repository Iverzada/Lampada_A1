package dto;

public class LampadaDTO {
    private int lamID;
    private String lamFabricante;
    private String lamModelo;

    public LampadaDTO() {
    }
    
    public int getLamID() {
        return lamID;
    }

    public void setLamID(int lamID) {
        this.lamID = lamID;
    }

    public String getLamFabricante() {
        return lamFabricante;
    }

    public void setLamFabricante(String lamFabricante) {
        this.lamFabricante = lamFabricante;
    }

    public String getLamModelo() {
        return lamModelo;
    }

    public void setLamModelo(String lamModelo) {
        this.lamModelo = lamModelo;
    }
}