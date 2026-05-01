
function guardarNombre() {
  const nombre = document.getElementById("nombre").value.trim();
  const apellido = document.getElementById("apellido").value.trim();

  if (!nombre || !apellido) {
    alert("Por favor completa tu nombre y apellido");
    return;
  }


     
  // GUARDAR POR SEPARADO
  
 
  localStorage.setItem("registroNombre", nombre);
  localStorage.setItem("registroApellido", apellido);




  window.location.href = "cedula.html";
}



