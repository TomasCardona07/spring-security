const API_BASE_URL = "https://tu-backend.com/api";
const ENDPOINTS = {
  login: "/auth/login",
  register: "/auth/register",
};

const btnShowLogin = document.getElementById("btn-show-login");
const btnShowRegister = document.getElementById("btn-show-register");
const loginForm = document.getElementById("login-form");
const registerForm = document.getElementById("register-form");
const statusEl = document.getElementById("status");

function setMode(mode) {
  const isLogin = mode === "login";
  loginForm.classList.toggle("hidden", !isLogin);
  registerForm.classList.toggle("hidden", isLogin);
  statusEl.textContent = "";
}

function setStatus(message, isError = false) {
  statusEl.textContent = message;
  statusEl.dataset.error = String(isError);
}

/**
 * Envía una petición JSON al backend y normaliza la respuesta.
 * @param {string} endpoint - Ruta relativa (ej. "/auth/login")
 * @param {Record<string, unknown>} payload - Datos del formulario
 * @returns {Promise<{ ok: boolean, status: number, data: any }>}
 */
async function sendAuthRequest(endpoint, payload) {
  const response = await fetch(`${API_BASE_URL}${endpoint}`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      // Si usas cookies de sesión en otro dominio, descomenta:
      // credentials: "include",
    },
    body: JSON.stringify(payload),
  });

  // Intenta leer JSON; si el servidor devuelve texto o vacío, evita romper el flujo
  const contentType = response.headers.get("content-type") || "";
  const data = contentType.includes("application/json")
    ? await response.json()
    : await response.text();

  if (!response.ok) {
    const errorMessage =
      (typeof data === "object" && data?.message) ||
      `Error HTTP ${response.status}`;
    throw new Error(errorMessage);
  }

  return { ok: true, status: response.status, data };
}

/**
 * Maneja la respuesta exitosa de login o registro.
 * Adapta esta función a la estructura real de tu backend.
 */
function handleAuthSuccess(action, data) {
  // Ejemplo común: tu backend devuelve { token, user }
  if (data && typeof data === "object" && data.token) {
    localStorage.setItem("auth_token", data.token);
  }

  const label = action === "login" ? "Sesión iniciada" : "Registro completado";
  setStatus(`${label}.`, false);
}

async function onFormSubmit(event, action) {
  event.preventDefault();
  const form = event.currentTarget;
  const submitBtn = form.querySelector('button[type="submit"]');
  const payload = Object.fromEntries(new FormData(form).entries());

  submitBtn.disabled = true;
  setStatus("Enviando...");

  try {
    const { data } = await sendAuthRequest(ENDPOINTS[action], payload);
    handleAuthSuccess(action, data);
    form.reset();
  } catch (error) {
    setStatus(error.message || "Error de conexión.", true);
  } finally {
    submitBtn.disabled = false;
  }
}
console.log(payload);

btnShowLogin.addEventListener("click", () => setMode("login"));
btnShowRegister.addEventListener("click", () => setMode("register"));
loginForm.addEventListener("submit", (e) => onFormSubmit(e, "login"));
registerForm.addEventListener("submit", (e) => onFormSubmit(e, "register"));