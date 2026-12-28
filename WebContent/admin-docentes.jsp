<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*,entidades.Docente,entidades.OpcionCatalogo,java.net.URLEncoder" %>
<!doctype html>
<html lang="es"><head><link rel="stylesheet" href="${pageContext.request.contextPath}/css/StyleSheet.css"><meta charset="UTF-8"><title>Administrar docentes</title>

</head><body>
<header><b>Administración general</b><a href="${pageContext.request.contextPath}/admin/alumnos">Alumnos</a><a href="${pageContext.request.contextPath}/admin/cursos">Cursos</a><a href="${pageContext.request.contextPath}/admin/docentes">Docentes</a><a href="${pageContext.request.contextPath}/logout">Cerrar sesión</a></header>
<main>
<h1>Gestión de profesores</h1>
<% String msg=(String)session.getAttribute("mensaje"); if(msg!=null){ %><p class="ok"><%=msg%></p><% session.removeAttribute("mensaje"); } %>
<% if(request.getAttribute("error")!=null){ %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<%
Docente ed=(Docente)request.getAttribute("docenteEditar"); boolean editando=ed!=null;
List<OpcionCatalogo> paises=(List<OpcionCatalogo>)request.getAttribute("paises");
List<OpcionCatalogo> provincias=(List<OpcionCatalogo>)request.getAttribute("provincias");
List<OpcionCatalogo> localidades=(List<OpcionCatalogo>)request.getAttribute("localidades");
%>
<h2><%=editando?"Modificar profesor":"Alta de profesor"%></h2>
<p>Al crear un profesor se genera también su usuario. El nombre de usuario es el ID de usuario asignado por la base de datos. En modificación, dejá la contraseña vacía para conservar la actual.</p>
<form method="post" action="${pageContext.request.contextPath}/admin/docentes">
<input type="hidden" name="accion" value="<%=editando?"modificar":"crear"%>"><% if(editando){ %><input type="hidden" name="id" value="<%=ed.getId()%>"><% } %>
<div class="form-grid">
<label>Legajo *<input type="number" name="legajo" required min="1" value="<%=editando?ed.getLegajo():""%>"></label>
<label>DNI *<input type="number" name="dni" required min="1" value="<%=editando?ed.getDni():""%>"></label>
<label>Nombre *<input name="nombre" maxlength="45" required value="<%=editando?ed.getNombre():""%>"></label>
<label>Apellido *<input name="apellido" maxlength="45" required value="<%=editando?ed.getApellido():""%>"></label>
<label>Fecha de nacimiento<input type="date" name="fechaNac" value="<%=editando&&ed.getFechaNac()!=null?ed.getFechaNac():""%>"></label>
<label>Dirección<input name="direccion" maxlength="45" value="<%=editando&&ed.getDireccion()!=null?ed.getDireccion():""%>"></label>
<label>Email *<input type="email" name="email" maxlength="45" required value="<%=editando?ed.getEmail():""%>"></label>
<label>Teléfono<input type="text" inputmode="tel" name="telefono" value="<%=editando&&ed.getTelefono()!=null?ed.getTelefono():""%>"></label>
<label>País *<select name="pais" id="pais" required><option value="">Seleccione país</option><% if(paises!=null)for(OpcionCatalogo o:paises){%><option value="<%=o.getId()%>" <%=editando&&ed.getPaisId()==o.getId()?"selected":(!editando&&o.getId()==1?"selected":"")%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></label>
<label>Provincia *<select name="provincia" id="provincia" required><option value="">Seleccione provincia</option><% if(provincias!=null)for(OpcionCatalogo o:provincias){%><option data-pais="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=editando&&ed.getProvinciaId()==o.getId()?"selected":(!editando&&o.getId()==1?"selected":"")%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></label>
<label>Localidad *<select name="localidad" id="localidad" required><option value="">Seleccione localidad</option><% if(localidades!=null)for(OpcionCatalogo o:localidades){%><option data-provincia="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=editando&&ed.getLocalidadId()==o.getId()?"selected":(!editando&&o.getId()==1?"selected":"")%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></label>
<label>ID carrera *<input type="number" name="carrera" min="1" required value="<%=editando?ed.getCarreraId():1%>"></label>
<label>Contraseña <%=editando?"(opcional)":"inicial *"%><input type="password" name="clave" maxlength="45" <%=editando?"":"required"%> autocomplete="new-password"></label>
</div><button type="submit"><%=editando?"Guardar cambios":"Crear profesor y usuario"%></button>
<% if(editando){ %><a href="${pageContext.request.contextPath}/admin/docentes">Cancelar edición</a><% } %>
</form>

<h2>Profesores activos</h2>
<form method="get" action="${pageContext.request.contextPath}/admin/docentes"><input name="buscar" placeholder="Buscar por nombre, apellido, legajo, DNI o email" value="<%=request.getAttribute("buscar")%>"><button type="submit">Buscar</button></form>
<p>Podés modificar los datos directamente en cada fila. Presioná «Guardar» para confirmar los cambios. Para conservar la contraseña, dejá el campo de nueva contraseña vacío.</p>
<div class="table-wrap"><table><thead><tr><th>Legajo</th><th>DNI</th><th>Nombre</th><th>Apellido</th><th>Fecha de nacimiento</th><th>Dirección</th><th>Email</th><th>Teléfono</th><th>País</th><th>Provincia</th><th>Localidad</th><th>Carrera</th><th>Usuario</th><th>Acciones</th></tr></thead><tbody>
<% List<Docente> lista=(List<Docente>)request.getAttribute("docentes"); if(lista!=null && !lista.isEmpty()){for(Docente d:lista){ String fid="editar-"+d.getId(); %>
<tr class="editing">
<td><form id="<%=fid%>" method="post" action="${pageContext.request.contextPath}/admin/docentes"><input type="hidden" name="accion" value="modificar"><input type="hidden" name="id" value="<%=d.getId()%>"><input type="number" name="legajo" required min="1" value="<%=d.getLegajo()%>"></form></td>
<td><input type="number" name="dni" min="1" required value="<%=d.getDni()%>" form="<%=fid%>"></td>
<td><input name="nombre" maxlength="45" required value="<%=d.getNombre()%>" form="<%=fid%>"></td>
<td><input name="apellido" maxlength="45" required value="<%=d.getApellido()%>" form="<%=fid%>"></td>
<td><input type="date" name="fechaNac" value="<%=d.getFechaNac()==null?"":d.getFechaNac()%>" form="<%=fid%>"></td>
<td><input name="direccion" maxlength="45" value="<%=d.getDireccion()==null?"":d.getDireccion()%>" form="<%=fid%>"></td>
<td><input type="email" name="email" maxlength="45" required value="<%=d.getEmail()==null?"":d.getEmail()%>" form="<%=fid%>"></td>
<td><input type="text" inputmode="tel" name="telefono" value="<%=d.getTelefono()==null?"":d.getTelefono()%>" form="<%=fid%>"></td>
<td><select name="pais" class="pais" required form="<%=fid%>"><%if(paises!=null)for(OpcionCatalogo o:paises){%><option value="<%=o.getId()%>" <%=d.getPaisId()==o.getId()?"selected":""%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></td>
<td><select name="provincia" class="provincia" required form="<%=fid%>"><%if(provincias!=null)for(OpcionCatalogo o:provincias){%><option data-pais="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=d.getProvinciaId()==o.getId()?"selected":""%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></td>
<td><select name="localidad" class="localidad" required form="<%=fid%>"><%if(localidades!=null)for(OpcionCatalogo o:localidades){%><option data-provincia="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=d.getLocalidadId()==o.getId()?"selected":""%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></td>
<td><input type="number" name="carrera" min="1" required value="<%=d.getCarreraId()%>" form="<%=fid%>"></td><td><%=d.getUsuarioId()%></td>
<td class="actions"><input type="password" name="clave" maxlength="45" placeholder="Nueva contraseña (opcional)" autocomplete="new-password" form="<%=fid%>"><button type="submit" form="<%=fid%>">Guardar</button>
<form method="post" action="${pageContext.request.contextPath}/admin/docentes" onsubmit="return confirm('¿Dar de baja al profesor? Su acceso al sistema quedará bloqueado.');"><input type="hidden" name="accion" value="baja"><input type="hidden" name="id" value="<%=d.getId()%>"><button class="danger" type="submit">Baja lógica</button></form></td></tr>
<% }}else{ %><tr><td colspan="14">No hay profesores que coincidan con la búsqueda.</td></tr><% } %>
</tbody></table></div>
<nav><% int pag=(Integer)request.getAttribute("pagina"), pags=(Integer)request.getAttribute("paginas"); String bus=(String)request.getAttribute("buscar"); for(int i=1;i<=pags;i++){ %><a href="${pageContext.request.contextPath}/admin/docentes?pagina=<%=i%>&amp;buscar=<%=URLEncoder.encode(bus,"UTF-8")%>"><%=i%></a> <% } %></nav>
</main>
<script>
function filtrar(select, atributo, valor){var anterior=select.value,opciones=select.options,elegido=false;for(var i=0;i<opciones.length;i++){var op=opciones[i];var mostrar=op.getAttribute(atributo)===String(valor);op.hidden=!mostrar;if(mostrar&&op.value===anterior)elegido=true;}if(!elegido){for(var j=0;j<opciones.length;j++){if(!opciones[j].hidden&&opciones[j].value){select.value=opciones[j].value;break;}}}}
function configurar(fila){var pais=fila.querySelector('.pais'),prov=fila.querySelector('.provincia'),loc=fila.querySelector('.localidad');if(!pais||!prov||!loc)return;function fp(){filtrar(prov,'data-pais',pais.value);fl();}function fl(){filtrar(loc,'data-provincia',prov.value);}pais.addEventListener('change',fp);prov.addEventListener('change',fl);fp();}
document.querySelectorAll('tr.editing').forEach(configurar);
var p=document.getElementById('pais'),pr=document.getElementById('provincia'),lo=document.getElementById('localidad');if(p&&pr&&lo){p.addEventListener('change',function(){filtrar(pr,'data-pais',p.value);filtrar(lo,'data-provincia',pr.value);});pr.addEventListener('change',function(){filtrar(lo,'data-provincia',pr.value);});p.dispatchEvent(new Event('change'));}
</script></body></html>
