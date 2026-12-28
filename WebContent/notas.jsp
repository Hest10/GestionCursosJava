<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<!doctype html>
<html lang="es"><head><link rel="stylesheet" href="${pageContext.request.contextPath}/css/StyleSheet.css"><meta charset="UTF-8"><title>Notas del curso</title>
</head><body>
<header><b>Panel docente</b><a href="${pageContext.request.contextPath}/docente/cursos">Volver a cursos</a><a href="${pageContext.request.contextPath}/logout">Cerrar sesión</a></header>
<main><h1>Alumnos y notas del curso</h1>
<p>Ingresá notas decimales entre 0 y 10. Para calificar a varios alumnos a la vez, marcá sus filas, completá las notas comunes y presioná «Aplicar a seleccionados». Después confirmá con «Guardar todas las notas».</p>
<% String msg=(String)session.getAttribute("mensaje"); if(msg!=null){ %><p class="ok"><%=msg%></p><% session.removeAttribute("mensaje"); } String err=(String)session.getAttribute("mensajeError"); if(err!=null){ %><p class="error"><%=err%></p><% session.removeAttribute("mensajeError"); } %>
<form method="post" action="${pageContext.request.contextPath}/docente/notas" id="notasForm">
<input type="hidden" name="curso" value="${curso}">
<section class="bulk-panel"><strong>Calificación masiva</strong><p>Seleccioná los alumnos a los que querés aplicar una o más notas. Los campos vacíos no modifican la nota actual.</p>
<label><input type="checkbox" id="seleccionarTodos"> Seleccionar todos los alumnos</label><br>
<label>Parcial 1 <input type="number" min="0" max="10" step="0.01" id="masivo_p1"></label>
<label>Parcial 2 <input type="number" min="0" max="10" step="0.01" id="masivo_p2"></label>
<label>Recuperatorio 1 <input type="number" min="0" max="10" step="0.01" id="masivo_r1"></label>
<label>Recuperatorio 2 <input type="number" min="0" max="10" step="0.01" id="masivo_r2"></label>
<button type="button" id="aplicarMasivo">Aplicar a seleccionados</button><span id="resultadoMasivo" aria-live="polite"></span>
</section>
<table><thead><tr><th>Seleccionar</th><th>Legajo</th><th>Alumno</th><th>Parcial 1</th><th>Parcial 2</th><th>Recup. 1</th><th>Recup. 2</th><th>Estado actual</th></tr></thead><tbody>
<% List<Map<String,Object>> alumnos=(List<Map<String,Object>>)request.getAttribute("alumnos"); if(alumnos!=null) for(Map<String,Object>a:alumnos){String id=String.valueOf(a.get("idAlumnosxcurso")); %>
<tr data-alumno-id="<%=id%>"><td class="student-select"><input type="checkbox" class="seleccionarAlumno" value="<%=id%>" aria-label="Seleccionar alumno"></td>
<td><%=a.get("Legajo")==null?"":a.get("Legajo")%><input type="hidden" name="id" value="<%=id%>"></td><td><%=a.get("Apellido")%>, <%=a.get("Nombre")%></td>
<% for(String k:new String[]{"parcial1","parcial2","recuperatorio1","recuperatorio2"}){String prefix=k.equals("parcial1")?"p1_":k.equals("parcial2")?"p2_":k.equals("recuperatorio1")?"r1_":"r2_";Object val=a.get(k); %>
<td><input class="nota" type="number" min="0" max="10" step="0.01" name="<%=prefix+id%>" value="<%=val==null?"":val%>" aria-label="<%=k%> alumno <%=id%>"></td><% } %>
<td><%=a.get("estado")==null?"Sin calificar":a.get("estado")%></td></tr><% } %>
</tbody></table><p><button type="submit">Guardar todas las notas</button></p></form>
<script>
(function(){
 var all=document.getElementById('seleccionarTodos');
 var checks=function(){return Array.prototype.slice.call(document.querySelectorAll('.seleccionarAlumno'));};
 all.addEventListener('change',function(){checks().forEach(function(c){c.checked=all.checked;});});
 checks().forEach(function(c){c.addEventListener('change',function(){all.checked=checks().length>0&&checks().every(function(x){return x.checked;});});});
 document.getElementById('aplicarMasivo').addEventListener('click',function(){
  var selected=checks().filter(function(c){return c.checked;});
  if(!selected.length){alert('Seleccioná al menos un alumno.');return;}
  var fields=[['masivo_p1','p1_'],['masivo_p2','p2_'],['masivo_r1','r1_'],['masivo_r2','r2_']];
  var changed=0;
  for(var i=0;i<fields.length;i++){
   var value=document.getElementById(fields[i][0]).value;
   if(value==='')continue;
   var n=Number(value);if(!Number.isFinite(n)||n<0||n>10){alert('Las notas deben estar entre 0 y 10.');return;}
   selected.forEach(function(ch){var row=ch.closest('tr');var input=row.querySelector('input[name="'+fields[i][1]+ch.value+'"]');if(input){input.value=value;changed++;}});
  }
  if(!changed){alert('Ingresá al menos una nota para aplicar.');return;}
  document.getElementById('resultadoMasivo').textContent=' Notas aplicadas a '+selected.length+' alumno(s). Aún falta presionar “Guardar todas las notas”.';
 });
 document.getElementById('notasForm').addEventListener('submit',function(e){
  var inputs=Array.prototype.slice.call(document.querySelectorAll('.nota'));
  for(var i=0;i<inputs.length;i++){if(inputs[i].value!=='' ){var n=Number(inputs[i].value);if(!Number.isFinite(n)||n<0||n>10){e.preventDefault();alert('Todas las notas deben estar entre 0 y 10.');return;}}}
 });
})();
</script></main></body></html>
