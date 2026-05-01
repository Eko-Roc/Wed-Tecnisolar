document.addEventListener("DOMContentLoaded", function () {
  const data = localStorage.getItem("usuarioTecnisolar");

  const btnCuenta = document.getElementById("btnCuenta");
  const usuarioBox = document.getElementById("usuarioBox");
  const usuarioNombre = document.getElementById("usuarioNombre");

  if (data && btnCuenta && usuarioBox && usuarioNombre) {
    let nombreUsuario = data;

    try {
      const usuario = JSON.parse(data);
      if (usuario.nombre) {
        nombreUsuario = usuario.nombre;
      }
    } catch (e) {
     
    }

    btnCuenta.style.display = "none";
    usuarioBox.style.display = "inline-flex";
    usuarioNombre.textContent = nombreUsuario;
  }
});

function cerrarSesion() {
  localStorage.removeItem("usuarioTecnisolar");
  localStorage.removeItem("nombreUsuario");
  location.reload();
}