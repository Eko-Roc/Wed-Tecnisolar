function guardarNombre() {
  const nombre = document.getElementById("nombre").value.trim();
  const apellidos = document.getElementById("apellidos").value.trim();

  if (!nombre || !apellidos) {
    alert("Por favor completa tu nombre y apellidos");
    return;
  }

  const nombreCompleto = nombre + " " + apellidos;

  localStorage.setItem("usuarioTecnisolar", nombreCompleto);

  window.location.href = "cedula.html";
}




function guardarNombre() {
  const nombre = document.getElementById("nombre").value.trim();
  const apellidos = document.getElementById("apellidos").value.trim();

  if (!nombre || !apellidos) {
    alert("Completa tu nombre y apellidos");
    return;
  }

  const nombreCompleto = nombre + " " + apellidos;


  localStorage.setItem("registroNombre", nombreCompleto);

  window.location.href = "cedula.html";
}


const usuario = localStorage.getItem("usuarioTecnisolar");

const btnCuenta = document.getElementById("btnCuenta");
const usuarioBox = document.getElementById("usuarioBox");
const usuarioNombre = document.getElementById("usuarioNombre");


if (usuario) {

  btnCuenta.style.display = "none";

 
  usuarioBox.style.display = "inline-flex";
 
}

function cerrarSesion() {
  localStorage.removeItem("usuarioTecnisolar");
  location.reload();
}

