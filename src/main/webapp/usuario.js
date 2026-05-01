document.addEventListener("DOMContentLoaded", () => {
  const data = localStorage.getItem("usuarioTecnisolar");
  const sesion = localStorage.getItem("sesionTecnisolar");

  const btnCuenta = document.getElementById("btnCuenta");
  const usuarioBox = document.getElementById("usuarioBox");
  const usuarioNombre = document.getElementById("usuarioNombre");


  if (data && sesion === "true" && btnCuenta && usuarioBox && usuarioNombre) {
    try {
      const usuario = JSON.parse(data);

      btnCuenta.style.display = "none";
      usuarioBox.style.display = "inline-flex";
      usuarioNombre.textContent = usuario.nombre || "Usuario";
    } catch (e) {
      console.error("Error al leer usuarioTecnisolar:", e);
    }
  }
});

function toggleMenuUsuario() {
  const menu = document.getElementById("menuUsuario");
  if (menu) {
    menu.style.display = menu.style.display === "block" ? "none" : "block";
  }
}

document.addEventListener("click", (e) => {
  const box = document.getElementById("usuarioBox");
  const menu = document.getElementById("menuUsuario");

  if (box && menu && !box.contains(e.target)) {
    menu.style.display = "none";
  }
});

function cerrarSesion() {
  localStorage.removeItem("sesionTecnisolar"); 
  window.location.href = "index.html";
}
