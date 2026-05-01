document.addEventListener("DOMContentLoaded", () => {
  const data = localStorage.getItem("usuarioTecnisolar");

  const btnCuenta = document.getElementById("btnCuenta");
  const usuarioBox = document.getElementById("usuarioBox");
  const usuarioNombre = document.getElementById("usuarioNombre");

  if (data && btnCuenta && usuarioBox && usuarioNombre) {
    try {
      const usuario = JSON.parse(data);

      btnCuenta.style.display = "none";
      usuarioBox.style.display = "inline-flex";
      usuarioNombre.textContent = usuario.nombre; // ✅ mostrar nombre
    } catch (e) {
      console.error("Usuario mal guardado en localStorage");
    }
  }
});

function cerrarSesion() {
  localStorage.removeItem("usuarioTecnisolar");
  window.location.href = "index.html";
}

function iniciarSesion(event) {
  event.preventDefault();

  const correo = document.getElementById("correo").value.trim();

  const data = localStorage.getItem("usuarioTecnisolar");

  if (!data) {
    alert("No existe ningún usuario registrado");
    return;
  }

  const usuario = JSON.parse(data);

  if (usuario.correo !== correo) {
    alert("Correo incorrecto");
    return;
  }

  localStorage.setItem("sesionTecnisolar", "true");

  localStorage.setItem("usuarioTecnisolar", JSON.stringify(usuario));

  window.location.href = "index.html";
}
