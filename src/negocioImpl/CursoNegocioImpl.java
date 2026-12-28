package negocioImpl;
import DAO.*;import DAOImpl.*;import entidades.Curso;import java.util.List;import java.util.Map;import negocio.CursoNegocio;

public class CursoNegocioImpl implements CursoNegocio{
	 private CursoDAO dao=new CursoDAOImpl();
	 
	 public List<Curso> cursosDocente(int id)throws Exception{	
		 if(id<=0)throw new IllegalArgumentException("Identificador de docente inválido.");return dao.cursosDocente(id);		 
	}
	 public List<Curso> listarCursos()throws Exception{
		 return dao.listarCursos();
	}
     public List<Map<String,String>> listarMaterias()throws Exception{
    	 return dao.listarMaterias();
    }
     public List<Map<String,String>> listarDocentes()throws Exception{
    	 return dao.listarDocentes(); 
    }
     public void validarCurso(String descrip,int mat,int doc,int anio,int sem,int cap)throws Exception {
          if(descrip==null||descrip.trim().isEmpty())throw new IllegalArgumentException("La descripción del curso es obligatoria.");
          if(descrip.trim().length()>100)throw new IllegalArgumentException("La descripción admite hasta 100 caracteres.");
          if(mat<=0||doc<=0)throw new IllegalArgumentException("Seleccione una materia y un docente válidos.");
          if(anio<2000||anio>2100)throw new IllegalArgumentException("El año del curso no es válido.");
          if(sem<1||sem>2)throw new IllegalArgumentException("El semestre debe ser 1 o 2.");
          if(cap<1||cap>1000)throw new IllegalArgumentException("La capacidad debe estar entre 1 y 1000.");          
     }
     public void agregar(String d,int m,int doc,int anio,int sem,int cap)throws Exception{
          validarCurso(d,m,doc,anio,sem,cap);          
          dao.agregar(d.trim(),m,doc,anio,sem,cap);         
     }
}
