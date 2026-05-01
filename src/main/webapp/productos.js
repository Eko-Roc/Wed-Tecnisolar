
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
