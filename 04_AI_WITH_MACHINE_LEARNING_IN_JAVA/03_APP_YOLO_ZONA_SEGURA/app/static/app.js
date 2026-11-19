// Interfaz de Zona Segura: elegir fuente, dibujar la zona y mostrar resultados
const $ = (id) => document.getElementById(id);

let modo = "foto";
let zona = ZONA_DEFECTO.map((p) => [...p]);
let dibujando = false, puntos = [];
let trabajo = null, temporizador = null;
let stream = null, sesion = null, enviando = false;

// ---------- Mostrar en el escenario ----------
function medioVisible() {
  if ($("vista").style.display === "block") return $("vista");
  if ($("camara").style.display === "block") return $("camara");
  return null;
}
function mostrar(elemento) {
  $("vista").style.display = elemento === "vista" ? "block" : "none";
  $("camara").style.display = elemento === "camara" ? "block" : "none";
  $("vacio").style.display = elemento ? "none" : "block";
  setTimeout(dibujarZona, 50);
}

// El lienzo se coloca justo encima de la imagen o video para dibujar la zona
function dibujarZona() {
  const lienzo = $("lienzo"), medio = medioVisible(), g = lienzo.getContext("2d");
  if (!medio) { lienzo.width = 0; return; }
  const r = medio.getBoundingClientRect(), e = $("escenario").getBoundingClientRect();
  lienzo.style.left = (r.left - e.left) + "px";
  lienzo.style.top = (r.top - e.top) + "px";
  lienzo.width = r.width; lienzo.height = r.height;
  g.clearRect(0, 0, r.width, r.height);
  if (!dibujando && $("vista").dataset.procesada === "1") return;   // la imagen del servidor ya trae la zona
  const pts = dibujando ? puntos : zona;
  if (!pts.length) return;
  g.beginPath();
  pts.forEach(([x, y], i) => (i ? g.lineTo(x * r.width, y * r.height) : g.moveTo(x * r.width, y * r.height)));
  if (!dibujando || pts.length > 2) g.closePath();
  g.fillStyle = "rgba(211, 47, 47, .25)"; g.fill();
  g.strokeStyle = "#d32f2f"; g.lineWidth = 3; g.stroke();
}
window.addEventListener("resize", dibujarZona);

$("lienzo").addEventListener("click", (ev) => {
  const r = $("lienzo").getBoundingClientRect();
  puntos.push([(ev.clientX - r.left) / r.width, (ev.clientY - r.top) / r.height]);
  dibujarZona();
});
$("btnZona").onclick = () => {
  if (!dibujando) {
    if (!medioVisible()) return mensaje("Primero elige una foto, video o activa la camara.");
    dibujando = true; puntos = [];
    $("vista").dataset.procesada = "0";
    $("lienzo").style.pointerEvents = "auto";
    $("btnZona").textContent = "Terminar zona";
    $("ayuda").textContent = "Haz clic para marcar las esquinas (minimo 3).";
  } else {
    if (puntos.length < 3) return mensaje("Marca al menos 3 puntos.");
    zona = puntos; dibujando = false;
    $("lienzo").style.pointerEvents = "none";
    $("btnZona").textContent = "Dibujar zona";
    $("ayuda").textContent = "Zona guardada.";
    mensaje("");
  }
  dibujarZona();
};
$("btnZonaDefecto").onclick = () => { zona = ZONA_DEFECTO.map((p) => [...p]); $("ayuda").textContent = "Zona por defecto."; dibujarZona(); };

// ---------- Panel ----------
function mensaje(t) { $("mensaje").textContent = t || ""; }
function ajustes() {
  const f = new FormData();
  f.append("zona", JSON.stringify(zona));
  f.append("confianza", $("confianza").value / 100);
  f.append("aforo", $("aforo").value);
  f.append("celular", $("celular").checked ? "1" : "0");
  return f;
}
$("confianza").oninput = () => ($("txtConfianza").textContent = $("confianza").value);

function actualizarPanel(d) {
  $("nPersonas").textContent = d.personas ?? 0;
  $("nZona").textContent = d.en_zona ?? 0;
  $("nCelulares").textContent = d.celulares ?? 0;
  $("nDistintas").textContent = d.distintas ?? 0;
  $("nAlertas").textContent = d.alertas ?? 0;
  $("nFotograma").textContent = d.fotograma ?? 0;
  const problemas = [];
  if (d.en_zona > 0) problemas.push("PERSONA EN ZONA");
  if (d.aforo_superado) problemas.push("AFORO SUPERADO");
  if (d.celulares > 0) problemas.push("CELULAR");
  $("estado").className = "estado " + (problemas.length ? "alerta" : "ok");
  $("estado").textContent = problemas.length ? problemas.join(" · ") : "TODO EN ORDEN";
  if (d.nuevas && d.nuevas.length) cargarAlertas();
}
function verResultado(src) {
  $("vista").src = src; $("vista").dataset.procesada = "1"; mostrar("vista");
}

async function cargarAlertas() {
  const d = await (await fetch("/api/alertas")).json();
  $("totalAlertas").textContent = d.total;
  $("listaAlertas").innerHTML = d.alertas.length
    ? d.alertas.map((a) => `<a class="alerta-item" href="/salida/evidencias/${a.evidencia}" target="_blank">
        <img src="/salida/evidencias/${a.evidencia}" alt=""><span><b>${a.tipo_alerta}</b> · ${a.detalle}<br>${a.fecha_hora} (${a.origen})</span></a>`).join("")
    : "Aun no hay alertas.";
}

// ---------- Pestanas ----------
document.querySelectorAll(".pestanas button").forEach((b) => (b.onclick = () => cambiarModo(b.dataset.modo)));
function cambiarModo(nuevo) {
  pararCamara();
  modo = nuevo;
  document.querySelectorAll(".pestanas button").forEach((b) => b.classList.toggle("activa", b.dataset.modo === modo));
  ["foto", "video", "camara"].forEach((m) => $("ctl-" + m).classList.toggle("oculto", m !== modo));
  $("vista").dataset.procesada = "0"; $("resultadoVideo").innerHTML = ""; mensaje(""); mostrar(null);
}

// ---------- Foto ----------
$("archivoFoto").onchange = () => {
  const f = $("archivoFoto").files[0];
  $("btnFoto").disabled = !f;
  if (f) { $("vista").dataset.procesada = "0"; $("vista").onload = dibujarZona; $("vista").src = URL.createObjectURL(f); mostrar("vista"); }
};
$("btnFoto").onclick = async () => {
  const datos = ajustes();
  datos.append("foto", $("archivoFoto").files[0]);
  mensaje("Analizando...");
  const d = await (await fetch("/api/foto", { method: "POST", body: datos })).json();
  if (d.error) return mensaje(d.error);
  mensaje(""); verResultado(d.imagen); actualizarPanel(d);
};

// ---------- Video ----------
$("archivoVideo").onchange = () => {
  const f = $("archivoVideo").files[0];
  $("btnVideo").disabled = !f;
  if (!f) return;
  // Mostramos el primer cuadro para poder dibujar la zona encima
  const v = document.createElement("video");
  v.src = URL.createObjectURL(f); v.muted = true;
  v.onloadeddata = () => { v.currentTime = 0.1; };
  v.onseeked = () => {
    const c = document.createElement("canvas"); c.width = v.videoWidth; c.height = v.videoHeight;
    c.getContext("2d").drawImage(v, 0, 0);
    $("vista").dataset.procesada = "0"; $("vista").onload = dibujarZona; $("vista").src = c.toDataURL("image/jpeg"); mostrar("vista");
  };
};
$("btnVideo").onclick = async () => {
  const datos = ajustes();
  datos.append("video", $("archivoVideo").files[0]);
  $("btnVideo").disabled = true; $("btnCancelar").disabled = false;
  $("barra").classList.remove("oculto"); $("resultadoVideo").innerHTML = ""; mensaje("Subiendo video...");
  const d = await (await fetch("/api/video", { method: "POST", body: datos })).json();
  if (d.error) return mensaje(d.error);
  trabajo = d.id; mensaje("");
  temporizador = setInterval(revisarVideo, 400);
};
async function revisarVideo() {
  const d = await (await fetch("/api/video/" + trabajo)).json();
  $("barra").firstElementChild.style.width = d.progreso + "%";
  if (d.imagen) verResultado(d.imagen);
  actualizarPanel(d);
  if (!d.listo) return;
  clearInterval(temporizador);
  $("btnVideo").disabled = false; $("btnCancelar").disabled = true;
  if (d.error) return mensaje(d.error);
  $("resultadoVideo").innerHTML = `<video src="${d.video}" controls></video>
    <a class="enlace" href="${d.video}" download>Descargar video procesado</a>`;
  cargarAlertas();
}
$("btnCancelar").onclick = () => trabajo && fetch(`/api/video/${trabajo}/cancelar`, { method: "POST" });

// ---------- Camara ----------
$("btnCamara").onclick = async () => {
  try {
    stream = await navigator.mediaDevices.getUserMedia({ video: true });
  } catch (e) {
    return mensaje("No se pudo abrir la camara: " + e.message);
  }
  $("camara").srcObject = stream; await $("camara").play();
  mostrar("camara");
  sesion = Math.random().toString(36).slice(2);
  $("btnCamara").disabled = true; $("btnParar").disabled = false;
  const inicio = performance.now();
  temporizador = setInterval(() => enviarCuadro(inicio), 300);
};
async function enviarCuadro(inicio) {
  if (enviando || !stream) return;           // no enviar otro hasta que vuelva la respuesta
  enviando = true;
  const v = $("camara"), c = document.createElement("canvas");
  c.width = v.videoWidth; c.height = v.videoHeight; c.getContext("2d").drawImage(v, 0, 0);
  const cuadro = await new Promise((ok) => c.toBlob(ok, "image/jpeg", 0.8));
  const datos = ajustes();
  datos.append("frame", cuadro); datos.append("sesion", sesion);
  datos.append("t", ((performance.now() - inicio) / 1000).toFixed(1));
  try {
    const d = await (await fetch("/api/camara", { method: "POST", body: datos })).json();
    if (d.error) mensaje(d.error); else if (stream) { verResultado(d.imagen); actualizarPanel(d); }
  } finally { enviando = false; }
}
function pararCamara() {
  clearInterval(temporizador);
  if (stream) stream.getTracks().forEach((t) => t.stop());
  stream = null;
  $("btnCamara").disabled = false; $("btnParar").disabled = true;
}
$("btnParar").onclick = () => { pararCamara(); mostrar(null); };

cargarAlertas();
