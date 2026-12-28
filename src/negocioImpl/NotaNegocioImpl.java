package negocioImpl;

import DAO.NotaDAO;
import DAOImpl.NotaDAOImpl;
import entidades.Calificacion;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import negocio.NotaNegocio;

/** Implementación de las reglas de negocio para las calificaciones. */
public class NotaNegocioImpl implements NotaNegocio {
    private final NotaDAO dao = new NotaDAOImpl();
    
    @Override
    public boolean docenteTieneCurso(int cursoId, int docenteId) throws Exception {
        if (cursoId <= 0 || docenteId <= 0) return false;        
        return dao.docenteTieneCurso(cursoId, docenteId);        
    }

    @Override
    public List<Map<String, Object>> listarAlumnos(int cursoId) throws Exception {
        if (cursoId <= 0) throw new IllegalArgumentException("Curso inválido.");        
        return dao.listarAlumnos(cursoId);        
    }

    @Override
    public void guardarNotas(int cursoId, int docenteId, String[] ids, Map<String, String> notas) throws Exception {   
        if (cursoId <= 0 || docenteId <= 0) throw new IllegalArgumentException("Curso o docente inválido.");        
        List<Calificacion> calificaciones = new ArrayList<Calificacion>();       
        Set<Integer> vistos = new HashSet<Integer>();        
        if (ids != null) {       
            for (String raw : ids) {            
                int id = convertirPositivo(raw, "Inscripción inválida.");               
                if (!vistos.add(id)) continue;                
                Double p1 = nota(       valor(notas, "p1_" + id)    );
                Double p2 = nota(       valor(notas, "p2_" + id)    );
                Double r1 = nota(        valor(notas, "r1_" + id)     );
                Double r2 = nota(        valor(notas, "r2_" + id)     );                
                String estado = aprueba(p1, r1) && aprueba(p2, r2) ? "Regular" : "Libre";                
                calificaciones.add(new Calificacion(id, p1, p2, r1, r2, estado));                
            }
        }
        dao.guardarNotas(cursoId, docenteId, calificaciones);        
    }

    private String valor(Map<String, String> notas, String clave) {    
        return notas == null ? null : notas.get(clave);        
    }

    private int convertirPositivo(String s, String message) {    
        try {
            int n = Integer.parseInt(s);            
            if (n < 1) throw new IllegalArgumentException(message);            
            return n; 
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(message, e);
        }
    }

    private Double nota(String s) {    
        if (s == null || s.trim().isEmpty()) return null;       
        double n;
        try {
            n = Double.parseDouble(s.trim().replace(',', '.'));           
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Las notas deben ser números entre 0 y 10.", e);
        }
        if (Double.isNaN(n) || Double.isInfinite(n) || n < 0 || n > 10)       
            throw new IllegalArgumentException("Las notas deben estar entre 0 y 10.");
        return Double.valueOf(n);       
    }

    
    private boolean aprueba(Double parcial, Double recuperatorio) {    
        return (parcial != null && parcial.doubleValue() > 6.0) ||
               (recuperatorio != null && recuperatorio.doubleValue() > 6.0);
        
    }
}
