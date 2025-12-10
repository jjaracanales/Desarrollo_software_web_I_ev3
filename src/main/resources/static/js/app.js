// ========================================
// Global State
// ========================================
const state = {
    token: null,
    currentUser: null,
    practicas: [],
    estudiantes: [],
    empresas: [],
    jefesDirectos: [],
    profesores: [],
    currentPractica: null
};

// ========================================
// API Configuration
// ========================================
const API_BASE = 'http://localhost:8080/api';

// ========================================
// Utility Functions
// ========================================
function showToast(message, type = 'info') {
    const container = document.getElementById('toastContainer');
    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.textContent = message;

    container.appendChild(toast);

    setTimeout(() => {
        toast.style.animation = 'slideInRight 0.3s ease reverse';
        setTimeout(() => toast.remove(), 300);
    }, 3000);
}

function formatDate(dateString) {
    if (!dateString) return 'N/A';
    const date = new Date(dateString);
    return date.toLocaleDateString('es-CL', {
        year: 'numeric',
        month: 'long',
        day: 'numeric'
    });
}

function getAuthHeaders() {
    return {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${state.token}`
    };
}

// ========================================
// API Calls
// ========================================
async function login(username, password) {
    const response = await fetch(`${API_BASE}/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
    });

    if (!response.ok) {
        throw new Error('Credenciales inválidas');
    }

    return await response.json();
}

async function fetchPracticas() {
    const response = await fetch(`${API_BASE}/practicas`, {
        headers: getAuthHeaders()
    });

    if (!response.ok) throw new Error('Error al cargar prácticas');
    return await response.json();
}

async function fetchEstudiantes() {
    const response = await fetch(`${API_BASE}/estudiantes`, {
        headers: getAuthHeaders()
    });

    if (!response.ok) throw new Error('Error al cargar estudiantes');
    return await response.json();
}

async function fetchEmpresas() {
    const response = await fetch(`${API_BASE}/empresas`, {
        headers: getAuthHeaders()
    });

    if (!response.ok) throw new Error('Error al cargar empresas');
    return await response.json();
}

async function fetchJefesDirectos(empresaId = null) {
    const url = empresaId
        ? `${API_BASE}/jefes-directos/empresa/${empresaId}`
        : `${API_BASE}/jefes-directos`;

    const response = await fetch(url, {
        headers: getAuthHeaders()
    });

    if (!response.ok) throw new Error('Error al cargar jefes directos');
    return await response.json();
}

async function fetchProfesores() {
    const response = await fetch(`${API_BASE}/profesores`, {
        headers: getAuthHeaders()
    });

    if (!response.ok) throw new Error('Error al cargar profesores');
    return await response.json();
}

async function crearPractica(data) {
    const response = await fetch(`${API_BASE}/practicas`, {
        method: 'POST',
        headers: getAuthHeaders(),
        body: JSON.stringify(data)
    });

    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Error al crear práctica');
    }

    return await response.json();
}

async function actualizarPractica(id, data) {
    const response = await fetch(`${API_BASE}/practicas/${id}`, {
        method: 'PUT',
        headers: getAuthHeaders(),
        body: JSON.stringify(data)
    });

    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Error al actualizar práctica');
    }

    return await response.json();
}

async function eliminarPractica(id) {
    const response = await fetch(`${API_BASE}/practicas/${id}`, {
        method: 'DELETE',
        headers: getAuthHeaders()
    });

    if (!response.ok) {
        throw new Error('Error al eliminar práctica');
    }
}

// ========================================
// UI Rendering
// ========================================
function renderPracticas() {
    const container = document.getElementById('practicasList');
    const countBadge = document.getElementById('practicasCount');

    if (state.practicas.length === 0) {
        container.innerHTML = '<div class="loading">No hay prácticas registradas</div>';
        countBadge.textContent = '0 prácticas';
        return;
    }

    countBadge.textContent = `${state.practicas.length} práctica${state.practicas.length !== 1 ? 's' : ''}`;

    container.innerHTML = state.practicas.map(practica => `
        <div class="practica-card" onclick="showPracticaDetail(${practica.id})">
            <div class="practica-header">
                <div>
                    <h3 class="practica-title">${practica.estudianteNombre}</h3>
                    <p class="practica-subtitle">${practica.estudianteCarrera}</p>
                </div>
                <span class="estado-badge estado-${practica.estado}">${practica.estado.replace('_', ' ')}</span>
            </div>
            <div class="practica-info">
                <div class="info-row">
                    <strong>Empresa:</strong> ${practica.empresaNombre}
                </div>
                <div class="info-row">
                    <strong>Período:</strong> ${formatDate(practica.fechaInicio)} - ${formatDate(practica.fechaTermino)}
                </div>
                <div class="info-row">
                    <strong>Supervisor:</strong> ${practica.jefeDirectoNombre}
                </div>
                <div class="info-row">
                    <strong>Profesor:</strong> ${practica.profesorNombre}
                </div>
            </div>
        </div>
    `).join('');
}

function showPracticaDetail(id) {
    const practica = state.practicas.find(p => p.id === id);
    if (!practica) return;

    state.currentPractica = practica;

    const modal = document.getElementById('detalleModal');
    const content = document.getElementById('detalleContent');
    const actions = document.getElementById('detalleActions');

    content.innerHTML = `
        <div class="detail-grid">
            <div class="detail-section">
                <h3>📚 Información del Estudiante</h3>
                <div class="detail-item">
                    <label>Nombre Completo</label>
                    <p>${practica.estudianteNombre}</p>
                </div>
                <div class="detail-item">
                    <label>RUT</label>
                    <p>${practica.estudianteRut}</p>
                </div>
                <div class="detail-item">
                    <label>Carrera</label>
                    <p>${practica.estudianteCarrera}</p>
                </div>
            </div>
            
            <div class="detail-section">
                <h3>🏢 Información de la Empresa</h3>
                <div class="detail-item">
                    <label>Empresa</label>
                    <p>${practica.empresaNombre}</p>
                </div>
                <div class="detail-item">
                    <label>Dirección</label>
                    <p>${practica.empresaDireccion}</p>
                </div>
                <div class="detail-item">
                    <label>Teléfono</label>
                    <p>${practica.empresaTelefono}</p>
                </div>
            </div>
            
            <div class="detail-section">
                <h3>👔 Jefe Directo</h3>
                <div class="detail-item">
                    <label>Nombre</label>
                    <p>${practica.jefeDirectoNombre}</p>
                </div>
                <div class="detail-item">
                    <label>Cargo</label>
                    <p>${practica.jefeDirectoCargo}</p>
                </div>
                <div class="detail-item">
                    <label>Email</label>
                    <p>${practica.jefeDirectoEmail}</p>
                </div>
                <div class="detail-item">
                    <label>Teléfono</label>
                    <p>${practica.jefeDirectoTelefono}</p>
                </div>
            </div>
            
            <div class="detail-section">
                <h3>👨‍🏫 Profesor Supervisor</h3>
                <div class="detail-item">
                    <label>Nombre</label>
                    <p>${practica.profesorNombre}</p>
                </div>
                <div class="detail-item">
                    <label>Email</label>
                    <p>${practica.profesorEmail}</p>
                </div>
                <div class="detail-item">
                    <label>Teléfono</label>
                    <p>${practica.profesorTelefono}</p>
                </div>
            </div>
        </div>
        
        <div class="detail-section" style="margin-top: 1.5rem;">
            <h3>📅 Detalles de la Práctica</h3>
            <div class="detail-item">
                <label>Fecha de Inicio</label>
                <p>${formatDate(practica.fechaInicio)}</p>
            </div>
            <div class="detail-item">
                <label>Fecha de Término</label>
                <p>${formatDate(practica.fechaTermino)}</p>
            </div>
            <div class="detail-item">
                <label>Estado</label>
                <p><span class="estado-badge estado-${practica.estado}">${practica.estado.replace('_', ' ')}</span></p>
            </div>
            <div class="detail-item">
                <label>Descripción de Actividades</label>
                <p>${practica.descripcionActividades}</p>
            </div>
            ${practica.observaciones ? `
                <div class="detail-item">
                    <label>Observaciones</label>
                    <p>${practica.observaciones}</p>
                </div>
            ` : ''}
        </div>
    `;

    // Mostrar botones según rol
    if (state.currentUser.rol === 'PROFESOR') {
        actions.innerHTML = `
            <button class="btn btn-danger" onclick="confirmarEliminar(${practica.id})">Eliminar</button>
            <button class="btn btn-secondary" onclick="closeDetalleModal()">Cerrar</button>
        `;
    } else {
        actions.innerHTML = `
            <button class="btn btn-secondary" onclick="closeDetalleModal()">Cerrar</button>
        `;
    }

    modal.classList.add('active');
}

function closeDetalleModal() {
    document.getElementById('detalleModal').classList.remove('active');
}

async function confirmarEliminar(id) {
    if (!confirm('¿Está seguro de que desea eliminar esta práctica?')) {
        return;
    }

    try {
        await eliminarPractica(id);
        showToast('Práctica eliminada exitosamente', 'success');
        closeDetalleModal();
        await loadPracticas();
    } catch (error) {
        showToast(error.message, 'error');
    }
}

function populateSelects() {
    // Estudiantes
    const estudianteSelect = document.getElementById('estudianteId');
    estudianteSelect.innerHTML = '<option value="">Seleccione un estudiante</option>' +
        state.estudiantes.map(e => `<option value="${e.id}">${e.nombreCompleto} - ${e.rut}</option>`).join('');

    // Si es estudiante, pre-seleccionar su ID
    if (state.currentUser.rol === 'ESTUDIANTE') {
        const estudiante = state.estudiantes.find(e => e.usuario?.id === state.currentUser.userId);
        if (estudiante) {
            estudianteSelect.value = estudiante.id;
            estudianteSelect.disabled = true;
        }
    }

    // Empresas
    const empresaSelect = document.getElementById('empresaSelect');
    empresaSelect.innerHTML = '<option value="">Seleccione una empresa</option>' +
        state.empresas.map(e => `<option value="${e.id}">${e.nombre}</option>`).join('');

    // Profesores
    const profesorSelect = document.getElementById('profesorSupervisorId');
    profesorSelect.innerHTML = '<option value="">Seleccione un profesor</option>' +
        state.profesores.map(p => `<option value="${p.id}">${p.nombreCompleto}</option>`).join('');
}

// ========================================
// Event Handlers
// ========================================
async function handleLogin(e) {
    e.preventDefault();

    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const errorDiv = document.getElementById('loginError');

    try {
        const response = await login(username, password);

        state.token = response.token;
        state.currentUser = response;

        // Ocultar modal de login y mostrar app
        document.getElementById('loginModal').classList.remove('active');
        document.getElementById('app').style.display = 'block';

        // Actualizar UI con info del usuario
        document.getElementById('userDisplay').textContent =
            `${response.username} (${response.rol})`;

        // Cargar datos
        await loadInitialData();

        showToast(`Bienvenido, ${response.username}!`, 'success');
    } catch (error) {
        errorDiv.textContent = error.message;
        errorDiv.style.display = 'block';
    }
}

function handleLogout() {
    state.token = null;
    state.currentUser = null;
    state.practicas = [];

    document.getElementById('app').style.display = 'none';
    document.getElementById('loginModal').classList.add('active');
    document.getElementById('loginForm').reset();
}

async function handlePracticaSubmit(e) {
    e.preventDefault();

    const formData = {
        estudianteId: parseInt(document.getElementById('estudianteId').value),
        jefeDirectoId: parseInt(document.getElementById('jefeDirectoId').value),
        profesorSupervisorId: parseInt(document.getElementById('profesorSupervisorId').value),
        fechaInicio: document.getElementById('fechaInicio').value,
        fechaTermino: document.getElementById('fechaTermino').value,
        descripcionActividades: document.getElementById('descripcionActividades').value,
        estado: document.getElementById('estado').value,
        observaciones: document.getElementById('observaciones').value || null
    };

    try {
        await crearPractica(formData);
        showToast('Práctica creada exitosamente', 'success');
        document.getElementById('practicaForm').reset();
        await loadPracticas();
        switchTab('lista');
    } catch (error) {
        showToast(error.message, 'error');
    }
}

async function handleEmpresaChange(e) {
    const empresaId = e.target.value;
    const jefeSelect = document.getElementById('jefeDirectoId');

    if (!empresaId) {
        jefeSelect.disabled = true;
        jefeSelect.innerHTML = '<option value="">Primero seleccione una empresa</option>';
        return;
    }

    try {
        const jefes = await fetchJefesDirectos(empresaId);
        jefeSelect.disabled = false;
        jefeSelect.innerHTML = '<option value="">Seleccione un jefe directo</option>' +
            jefes.map(j => `<option value="${j.id}">${j.nombreCompleto} - ${j.cargo}</option>`).join('');
    } catch (error) {
        showToast('Error al cargar jefes directos', 'error');
    }
}

function handleDescripcionChange(e) {
    const counter = document.querySelector('.char-counter');
    const length = e.target.value.length;
    counter.textContent = `${length} / 50 caracteres mínimos`;

    if (length >= 50) {
        counter.style.color = 'var(--success)';
    } else {
        counter.style.color = 'var(--text-muted)';
    }
}

function switchTab(tabName) {
    // Actualizar botones
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.classList.remove('active');
        if (btn.dataset.tab === tabName) {
            btn.classList.add('active');
        }
    });

    // Actualizar contenido
    document.querySelectorAll('.tab-content').forEach(content => {
        content.classList.remove('active');
    });

    if (tabName === 'lista') {
        document.getElementById('listaTab').classList.add('active');
    } else if (tabName === 'nueva') {
        document.getElementById('nuevaTab').classList.add('active');
    }
}

// ========================================
// Data Loading
// ========================================
async function loadInitialData() {
    try {
        // Cargar todos los datos en paralelo
        const [practicas, estudiantes, empresas, profesores] = await Promise.all([
            fetchPracticas(),
            fetchEstudiantes(),
            fetchEmpresas(),
            fetchProfesores()
        ]);

        state.practicas = practicas;
        state.estudiantes = estudiantes;
        state.empresas = empresas;
        state.profesores = profesores;

        renderPracticas();
        populateSelects();
    } catch (error) {
        showToast('Error al cargar datos: ' + error.message, 'error');
    }
}

async function loadPracticas() {
    try {
        state.practicas = await fetchPracticas();
        renderPracticas();
    } catch (error) {
        showToast('Error al cargar prácticas: ' + error.message, 'error');
    }
}

// ========================================
// Initialization
// ========================================
document.addEventListener('DOMContentLoaded', () => {
    // Login form
    document.getElementById('loginForm').addEventListener('submit', handleLogin);

    // Logout button
    document.getElementById('logoutBtn').addEventListener('click', handleLogout);

    // Práctica form
    document.getElementById('practicaForm').addEventListener('submit', handlePracticaSubmit);

    // Empresa select change
    document.getElementById('empresaSelect').addEventListener('change', handleEmpresaChange);

    // Descripción character counter
    document.getElementById('descripcionActividades').addEventListener('input', handleDescripcionChange);

    // Tab buttons
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.addEventListener('click', () => switchTab(btn.dataset.tab));
    });

    // Modal close buttons
    document.getElementById('closeDetalleModal').addEventListener('click', closeDetalleModal);

    // Close modal on background click
    document.getElementById('detalleModal').addEventListener('click', (e) => {
        if (e.target.id === 'detalleModal') {
            closeDetalleModal();
        }
    });
});

// Make functions available globally
window.showPracticaDetail = showPracticaDetail;
window.closeDetalleModal = closeDetalleModal;
window.confirmarEliminar = confirmarEliminar;
