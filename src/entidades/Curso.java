package entidades;
public class Curso {
 private int id, anio, semestre, capacidad, docenteId;
 private String descripcion, materia, docenteNombre;
 public Curso(int id,String descripcion,String materia,int anio,int semestre,int capacidad,int docenteId){
  this(id,descripcion,materia,anio,semestre,capacidad,docenteId,"");
 }
 public Curso(int id,String descripcion,String materia,int anio,int semestre,int capacidad,int docenteId,String docenteNombre){
  this.id=id;this.descripcion=descripcion;this.materia=materia;this.anio=anio;this.semestre=semestre;this.capacidad=capacidad;this.docenteId=docenteId;this.docenteNombre=docenteNombre;
 }
 public int getId(){return id;} public String getDescripcion(){return descripcion;} public String getMateria(){return materia;}
 public int getAnio(){return anio;} public int getSemestre(){return semestre;} public int getCapacidad(){return capacidad;} public int getDocenteId(){return docenteId;} public String getDocenteNombre(){return docenteNombre;}
}
