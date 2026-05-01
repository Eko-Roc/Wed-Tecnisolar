function finalizarRegistro() {

  const nombre = localStorage.getItem("registroNombre");
  const cedula = localStorage.getItem("registroCedula");
  const apellido = localStorage.getItem("registroApellido");
  const telefono = localStorage.getItem("registroTelefono");
  const correo = document.getElementById("email").value.trim();

  console.log("DEBUG =>", { nombre, apellido, cedula, telefono, correo });

  if (!nombre || !cedula || !correo) {
    alert("❌ Faltan datos para crear la cuenta");
    return false;
  }

  // PASAR DATOS AL FORMULARIO
  document.getElementById("hiddenNombre").value = nombre;
  document.getElementById("hiddenCedula").value = cedula;
  document.getElementById("hiddenApellido").value = apellido || "";
  document.getElementById("hiddenTelefono").value = telefono || "";

  // GUARDAR USUARIO FINAL
  const usuario = {
    nombre: nombre,
    cedula: cedula,
    correo: correo
  };

  localStorage.setItem("usuarioTecnisolar", JSON.stringify(usuario));
  localStorage.setItem("sesionTecnisolar", "true");

  // LIMPIEZA
  localStorage.removeItem("registroNombre");
  localStorage.removeItem("registroCedula");
  localStorage.removeItem("registroApellido");
  localStorage.removeItem("registroTelefono");

  alert("✅ Cuenta creada correctamente");

  return true;
}