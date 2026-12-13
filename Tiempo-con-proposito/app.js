// Constante obligatoria del presupuesto diario en minutos
const PRESUPUESTO_DIARIO = 1440;

// Cambia el puerto o URL si tu backend Spring Boot corre en otro puerto/host
const API_BASE = "http://localhost:8080";

// Ajusta estas rutas según los @RequestMapping de tus *Controller.java
const RUTAS = {
  prioridades: "/api/prioridades",
  actividades: "/api/actividades"
};

// Estado simple en memoria para el prototipo funcional
let prioridades = [
  { id: 1, nombre: "Entregar proyecto de UX", metaMin: 360, activa: true },
  { id: 2, nombre: "Preparar parcial de cálculo", metaMin: 300, activa: true },
  { id: 3, nombre: "Retomar actividad física", metaMin: 180, activa: true }
];

let actividades = [
  { id: 101, nombre: "Clase de cálculo", fecha: "2026-12-09", inicioStr: "08:00", finStr: "10:00", inicioMin: 480, finMin: 600, duracion: 120, categoria: "Estudio", prioridadId: 2, estadoAuditoria: "Mantener", metaReduccion: null },
  { id: 102, nombre: "Turno laboral", fecha: "2026-12-09", inicioStr: "13:00", finStr: "17:00", inicioMin: 780, finMin: 1020, duracion: 240, categoria: "Trabajo", prioridadId: null, estadoAuditoria: "Mantener", metaReduccion: null },
  { id: 103, nombre: "Repaso del parcial", fecha: "2026-12-09", inicioStr: "18:30", finStr: "19:30", inicioMin: 1110, finMin: 1170, duracion: 60, categoria: "Estudio", prioridadId: 2, estadoAuditoria: "Mantener", metaReduccion: null }
];

// --- Helpers de red para conectar con Spring Boot ---
function normalizarPrioridad(item) {
  return {
    id: item.id ?? Date.now() + Math.random(),
    nombre: item.nombre ?? item.titulo ?? "Prioridad sin nombre",
    metaMin: Number(item.metaMin ?? item.minutosPlaneados ?? item.metaMinutos ?? 60),
    activa: item.activa !== undefined ? Boolean(item.activa) : true
  };
}

function normalizarActividad(item) {
  const inicioStr = item.inicioStr ?? item.horaInicio ?? "08:00";
  const finStr = item.finStr ?? item.horaFin ?? "09:00";
  const inicioMin = item.inicioMin ?? horaAMinutos(inicioStr);
  const finMin = item.finMin ?? horaAMinutos(finStr);
  const duracion = item.duracion ?? Math.max(1, finMin - inicioMin);

  return {
    id: item.id ?? Date.now() + Math.random(),
    nombre: item.nombre ?? item.titulo ?? "Actividad",
    fecha: item.fecha ?? "2026-12-10",
    inicioStr,
    finStr,
    inicioMin,
    finMin,
    duracion,
    categoria: item.categoria ?? "Estudio",
    prioridadId: item.prioridadId ?? null,
    estadoAuditoria: item.estadoAuditoria ?? "Mantener",
    metaReduccion: item.metaReduccion ?? null
  };
}

async function sincronizarDesdeBackend() {
  try {
    const resP = await fetch(`${API_BASE}${RUTAS.prioridades}`);
    if (resP.ok) {
      const dataP = await resP.json();
      if (Array.isArray(dataP) && dataP.length > 0) {
        prioridades = dataP.map(normalizarPrioridad);
      }
    }
  } catch (err) {
    console.warn("Backend no disponible para prioridades (usando estado local):", err.message);
  }

  try {
    const resA = await fetch(`${API_BASE}${RUTAS.actividades}`);
    if (resA.ok) {
      const dataA = await resA.json();
      if (Array.isArray(dataA) && dataA.length > 0) {
        actividades = dataA.map(normalizarActividad);
      }
    }
  } catch (err) {
    console.warn("Backend no disponible para actividades (usando estado local):", err.message);
  }

  renderizarTodo();
}

async function enviarAlBackend(ruta, payload) {
  try {
    const res = await fetch(`${API_BASE}${ruta}`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    return await res.json().catch(() => null);
  } catch (err) {
    console.warn(`No se pudo guardar en ${API_BASE}${ruta}:`, err.message);
    return null;
  }
}

// --- Navegación entre Inicio y los 5 módulos del dashboard ---
document.querySelectorAll("nav button").forEach((boton) => {
  boton.addEventListener("click", () => {
    document.querySelectorAll(".modulo").forEach((sec) => sec.classList.remove("active"));
    document.querySelectorAll(".nav-item").forEach((item) => item.classList.remove("active"));

    const destino = document.getElementById(boton.dataset.modulo);
    if (destino) destino.classList.add("active");
    boton.classList.add("active");
    renderizarTodo();
  });
});

// Botones internos del inicio que llevan a otro módulo
document.querySelectorAll("[data-go]").forEach((boton) => {
  boton.addEventListener("click", () => {
    document.querySelectorAll(".modulo").forEach((sec) => sec.classList.remove("active"));
    document.querySelectorAll(".nav-item").forEach((item) => item.classList.remove("active"));

    const destino = document.getElementById(boton.dataset.go);
    if (destino) destino.classList.add("active");
    const navDestino = document.querySelector(`[data-modulo="${boton.dataset.go}"]`);
    if (navDestino) navDestino.classList.add("active");
  });
});

// Login básico del prototipo para mostrar el dashboard
document.getElementById("login-form")?.addEventListener("submit", (e) => {
  e.preventDefault();
  const usuario = document.getElementById("login-usuario")?.value.trim() || "Usuario";
  document.body.classList.remove("login-visible");
  const saludo = document.querySelector("#mod-inicio h1");
  if (saludo) saludo.innerHTML = `Hola, ${usuario} <span aria-hidden="true">👋</span>`;
  document.querySelectorAll(".modulo").forEach((sec) => sec.classList.remove("active"));
  document.getElementById("mod-inicio")?.classList.add("active");
  renderizarTodo();
});

// --- Módulo 1: Presupuesto diario ---
const inputSueno = document.getElementById("min-sueno");
const inputFijos = document.getElementById("min-fijos");
const saldoDisponibleEl = document.getElementById("saldo-disponible");

function actualizarPresupuesto() {
  const sueno = Math.max(0, Number(inputSueno?.value) || 0);
  const fijos = Math.max(0, Number(inputFijos?.value) || 0);
  const disponible = Math.max(0, PRESUPUESTO_DIARIO - sueno - fijos);

  if (saldoDisponibleEl) saldoDisponibleEl.textContent = disponible;

  const saldoModulo = document.getElementById("saldo-disponible-module");
  if (saldoModulo) saldoModulo.textContent = disponible;

  const tituloPresupuesto = document.querySelector("#mod-presupuesto h2");
  if (tituloPresupuesto) tituloPresupuesto.textContent = `Presupuesto Diario (${PRESUPUESTO_DIARIO} min)`;
}

inputSueno?.addEventListener("input", actualizarPresupuesto);
inputFijos?.addEventListener("input", actualizarPresupuesto);

// --- Módulo 2: Gestión de prioridades (máximo 4 activas) ---
const formPrioridad = document.getElementById("form-prioridad");
const mensajePrioridad = document.getElementById("mensaje-prioridad");
const listaPrioridades = document.getElementById("lista-prioridades");
const selectPrioridad = document.getElementById("act-prioridad");

formPrioridad?.addEventListener("submit", async (e) => {
  e.preventDefault();
  if (mensajePrioridad) mensajePrioridad.textContent = "";

  const activasActuales = prioridades.filter((p) => p.activa).length;
  if (activasActuales >= 4) {
    if (mensajePrioridad) {
      mensajePrioridad.textContent = "Solo puedes tener máximo 4 prioridades activas a la vez.";
    }
    return;
  }

  const nombre = document.getElementById("nombre-prioridad").value.trim();
  const metaMin = Number(document.getElementById("meta-prioridad").value);
  if (!nombre || metaMin <= 0) return;

  const nuevaPrioridad = { id: Date.now(), nombre, metaMin, activa: true };
  const respuestaBackend = await enviarAlBackend(RUTAS.prioridades, {
    nombre,
    metaMin,
    minutosPlaneados: metaMin,
    activa: true
  });

  if (respuestaBackend && respuestaBackend.id) {
    nuevaPrioridad.id = respuestaBackend.id;
  }

  prioridades.push(nuevaPrioridad);
  formPrioridad.reset();
  if (mensajePrioridad) {
    mensajePrioridad.textContent = respuestaBackend
      ? "Prioridad guardada en el backend."
      : "Prioridad guardada en el prototipo local.";
  }
  renderizarTodo();
});

function alternarPrioridad(id) {
  const objetivo = prioridades.find((p) => p.id === id);
  if (!objetivo) return;

  if (!objetivo.activa) {
    const activas = prioridades.filter((p) => p.activa).length;
    if (activas >= 4) {
      if (mensajePrioridad) {
        mensajePrioridad.textContent = "Ya tienes 4 prioridades activas. Desactiva una antes de activar otra.";
      }
      return;
    }
  }

  if (mensajePrioridad) mensajePrioridad.textContent = "";
  objetivo.activa = !objetivo.activa;
  renderizarTodo();
}

// --- Utilidades de tiempo y colisiones ---
function horaAMinutos(horaStr) {
  const [h, m] = horaStr.split(":").map(Number);
  return (h || 0) * 60 + (m || 0);
}

function minutosAHoras(minutos) {
  const horas = minutos / 60;
  return Number.isInteger(horas) ? String(horas) : horas.toFixed(1);
}

function hayCruceHorario(fecha, inicioMin, finMin) {
  return actividades.some((act) => {
    if (act.fecha !== fecha) return false;
    return inicioMin < act.finMin && finMin > act.inicioMin;
  });
}

// --- Módulo 3: Registro de actividades ---
const formActividad = document.getElementById("form-actividad");
const alertaActividad = document.getElementById("alerta-actividad");
const listaActividades = document.getElementById("lista-actividades");

formActividad?.addEventListener("submit", async (e) => {
  e.preventDefault();
  if (alertaActividad) alertaActividad.textContent = "";

  const nombre = document.getElementById("act-nombre").value.trim();
  const fecha = document.getElementById("act-fecha").value;
  const inicioStr = document.getElementById("act-inicio").value;
  const finStr = document.getElementById("act-fin").value;
  const categoria = document.getElementById("act-categoria").value;
  const prioridadId = Number(document.getElementById("act-prioridad").value) || null;

  if (!nombre || !fecha || !inicioStr || !finStr || !categoria) {
    if (alertaActividad) alertaActividad.textContent = "Completa todos los campos obligatorios.";
    return;
  }

  const inicioMin = horaAMinutos(inicioStr);
  const finMin = horaAMinutos(finStr);
  const duracion = finMin - inicioMin;

  if (duracion <= 0) {
    if (alertaActividad) alertaActividad.textContent = "La hora final debe ser mayor que la hora inicial.";
    return;
  }

  if (hayCruceHorario(fecha, inicioMin, finMin)) {
    if (alertaActividad) alertaActividad.textContent = "Cruce de horario detectado en esta fecha.";
    return;
  }

  const nuevaActividad = {
    id: Date.now(),
    nombre,
    fecha,
    inicioStr,
    finStr,
    inicioMin,
    finMin,
    duracion,
    categoria,
    prioridadId,
    estadoAuditoria: "Mantener",
    metaReduccion: null
  };

  const respuestaBackend = await enviarAlBackend(RUTAS.actividades, {
    nombre,
    fecha,
    horaInicio: inicioStr,
    horaFin: finStr,
    inicioStr,
    finStr,
    duracion,
    categoria,
    prioridadId
  });

  if (respuestaBackend && respuestaBackend.id) {
    nuevaActividad.id = respuestaBackend.id;
  }

  actividades.push(nuevaActividad);
  formActividad.reset();
  if (alertaActividad) {
    alertaActividad.textContent = respuestaBackend
      ? "Actividad guardada en el backend."
      : "Actividad guardada en el prototipo local.";
  }
  renderizarTodo();
});

// --- Módulo 4: Auditoría ---
const resumenCategorias = document.getElementById("resumen-categorias");
const listaAuditoria = document.getElementById("lista-auditoria");

function cambiarEstadoAuditoria(id, nuevoEstado) {
  if (nuevoEstado === "Eliminar") {
    actividades = actividades.filter((a) => a.id !== id);
    renderizarTodo();
    return;
  }

  const act = actividades.find((a) => a.id === id);
  if (!act) return;

  act.estadoAuditoria = nuevoEstado;
  if (nuevoEstado !== "Reducir") {
    act.metaReduccion = null;
  }
  renderizarTodo();
}

function guardarMetaReduccion(id, valorInput) {
  const act = actividades.find((a) => a.id === id);
  if (!act) return;
  const meta = Number(valorInput);
  if (meta > 0 && meta < act.duracion) {
    act.metaReduccion = meta;
    renderizarRevision();
  }
}

// --- Renderizado general ---
function renderizarTodo() {
  actualizarPresupuesto();

  const activasEl = document.getElementById("prioridades-activas");
  if (activasEl) {
    const activas = prioridades.filter((p) => p.activa).length;
    activasEl.innerHTML = `${activas} <small>/ 4</small>`;
  }

  const actividadesEl = document.getElementById("actividades-registradas");
  if (actividadesEl) {
    actividadesEl.innerHTML = `${actividades.length} <small>esta semana</small>`;
  }

  if (listaPrioridades && selectPrioridad) {
    listaPrioridades.innerHTML = "";
    selectPrioridad.innerHTML = `<option value="">Sin prioridad asociada</option>`;

    prioridades.forEach((p) => {
      const li = document.createElement("li");
      li.innerHTML = `
        <span><strong>${p.nombre}</strong> — Meta: ${p.metaMin} min (${p.activa ? "Activa" : "Inactiva"})</span>
        <button type="button" onclick="alternarPrioridad(${p.id})">
          ${p.activa ? "Desactivar" : "Activar"}
        </button>
      `;
      listaPrioridades.appendChild(li);

      if (p.activa) {
        const option = document.createElement("option");
        option.value = p.id;
        option.textContent = p.nombre;
        selectPrioridad.appendChild(option);
      }
    });
  }

  if (listaActividades) {
    listaActividades.innerHTML = "";
    actividades.forEach((a) => {
      const li = document.createElement("li");
      li.innerHTML = `
        <span><strong>${a.nombre}</strong> (${a.fecha} | ${a.inicioStr}-${a.finStr} | ${a.duracion} min) - ${a.categoria}</span>
      `;
      listaActividades.appendChild(li);
    });
  }

  const totalesCat = {};
  actividades.forEach((a) => {
    totalesCat[a.categoria] = (totalesCat[a.categoria] || 0) + a.duracion;
  });

  if (resumenCategorias) {
    resumenCategorias.innerHTML = Object.keys(totalesCat).length
      ? Object.entries(totalesCat)
          .map(([cat, mins]) => `<p><strong>${cat}:</strong> ${mins} min</p>`)
          .join("")
      : "<p>Aún no hay actividades registradas.</p>";
  }

  if (listaAuditoria) {
    listaAuditoria.innerHTML = "";
    actividades.forEach((a) => {
      const li = document.createElement("li");
      const mostrarMeta = a.estadoAuditoria === "Reducir";

      li.innerHTML = `
        <span>${a.nombre} (${a.duracion} min)</span>
        <div>
          <select onchange="cambiarEstadoAuditoria(${a.id}, this.value)">
            <option value="Mantener" ${a.estadoAuditoria === "Mantener" ? "selected" : ""}>Mantener</option>
            <option value="Reducir" ${a.estadoAuditoria === "Reducir" ? "selected" : ""}>Reducir</option>
            <option value="Eliminar">Eliminar</option>
          </select>
          ${
            mostrarMeta
              ? `<input type="number" min="1" max="${a.duracion - 1}" placeholder="Nueva meta (min)" value="${a.metaReduccion || ""}" onchange="guardarMetaReduccion(${a.id}, this.value)" required />`
              : ""
          }
        </div>
      `;
      listaAuditoria.appendChild(li);
    });
  }

  renderizarRevision();
}

// --- Módulo 5: Revisión semanal ---
const listaRevision = document.getElementById("lista-revision");

function renderizarRevision() {
  if (!listaRevision) return;
  listaRevision.innerHTML = "";
  prioridades.forEach((p) => {
    const ejecutados = actividades
      .filter((a) => a.prioridadId === p.id)
      .reduce((acc, a) => acc + a.duracion, 0);

    const li = document.createElement("li");
    li.innerHTML = `
      <span><strong>${p.nombre}</strong>: Planeados ${p.metaMin} min vs. Registrados ${ejecutados} min</span>
    `;
    listaRevision.appendChild(li);
  });
}

// Inicializa la vista al cargar e intenta sincronizar con el backend
renderizarTodo();
sincronizarDesdeBackend();