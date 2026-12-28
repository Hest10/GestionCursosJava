package entidades;
public class Usuario {
    private int id, docenteId;
    private String nombre, perfil;
    public Usuario(int id, int docenteId, String nombre, String perfil) {
        this.id=id; this.docenteId=docenteId; this.nombre=nombre; this.perfil=perfil;
    }
    public int getId(){return id;} 
    public int getDocenteId(){return docenteId;}
    public String getNombre(){return nombre;}
    public String getPerfil(){return perfil;}
}
