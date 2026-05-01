
function cerrarSesion() {
  localStorage.removeItem("usuarioTecnisolar");
  location.reload();
}




function guardarCedula() {
  const cedula = document.getElementById("cedula").value.trim();
  const telefono = document.getElementById("telefono").value.trim();
  
  
  if (!telefono || !cedula) {
    alert("Por favor ingresa tu numero");
    return;
  }
    
      // GUARDAR TODO
      
  localStorage.setItem("registroTelefono", telefono);
  localStorage.setItem("registroCedula", cedula);


// SIGUIENTE PÁGINA
  window.location.href = "correo.html";
}