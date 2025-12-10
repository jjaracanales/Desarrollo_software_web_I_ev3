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
            <button class="btn btn-primary" onclick="abrirEditarPractica(${practica.id})">✏️ Editar</button>
            <button class="btn btn-danger" onclick="confirmarEliminar(${practica.id})">🗑️ Eliminar</button>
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

function abrirEditarPractica(id) {
    const practica = state.practicas.find(p => p.id === id);
    if (!practica) return;

    // Cerrar modal de detalles
    closeDetalleModal();

    // Llenar formulario de edición
    document.getElementById('editEstudianteId').value = practica.estudianteId;
    document.getElementById('editProfesorSupervisorId').value = practica.profesorSupervisorId;
    document.getElementById('editEmpresaSelect').value = practica.empresaId;
    document.getElementById('editFechaInicio').value = practica.fechaInicio;
    document.getElementById('editFechaTermino').value = practica.fechaTermino;
    document.getElementById('editEstado').value = practica.estado;
    document.getElementById('editDescripcionActividades').value = practica.descripcionActividades;
    document.getElementById('editObservaciones').value = practica.observaciones || '';

    // Actualizar contador de caracteres
    const descripcion = document.getElementById('editDescripcionActividades');
    const counter = document.getElementById('editCharCounter');
    counter.textContent = `${descripcion.value.length} / 50 caracteres mínimos`;

    // Cargar jefes directos de la empresa seleccionada
    if (practica.empresaId) {
        handleEditEmpresaChange(practica.empresaId, practica.jefeDirectoId);
    }

    // Abrir modal de edición
    document.getElementById('editModal').classList.add('active');
    state.currentPractica = practica;
}

async function handleEditEmpresaChange(empresaId, jefeDirectoId = null) {
    const jefeSelect = document.getElementById('editJefeDirectoId');
    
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
        
        if (jefeDirectoId) {
            jefeSelect.value = jefeDirectoId;
        }
    } catch (error) {
        showToast('Error al cargar jefes directos', 'error');
    }
}

function closeEditModal() {
    document.getElementById('editModal').classList.remove('active');
    document.getElementById('editForm').reset();
}

async function handleEditFormSubmit(e) {
    e.preventDefault();

    const formData = {
        estudianteId: parseInt(document.getElementById('editEstudianteId').value),
        profesorSupervisorId: parseInt(document.getElementById('editProfesorSupervisorId').value),
        jefeDirectoId: parseInt(document.getElementById('editJefeDirectoId').value),
        fechaInicio: document.getElementById('editFechaInicio').value,
        fechaTermino: document.getElementById('editFechaTermino').value,
        estado: document.getElementById('editEstado').value,
        descripcionActividades: document.getElementById('editDescripcionActividades').value,
        observaciones: document.getElementById('editObservaciones').value || null
    };

    try {
        await actualizarPractica(state.currentPractica.id, formData);
        showToast('Práctica actualizada exitosamente', 'success');
        closeEditModal();
        await loadPracticas();
    } catch (error) {
        showToast(error.message, 'error');
    }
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

    // También poblar selects del formulario de edición
    populateEditSelects();
}

function populateEditSelects() {
    // Estudiantes para edición
    const editEstudianteSelect = document.getElementById('editEstudianteId');
    if (editEstudianteSelect) {
        editEstudianteSelect.innerHTML = '<option value="">Seleccione un estudiante</option>' +
            state.estudiantes.map(e => `<option value="${e.id}">${e.nombreCompleto} - ${e.rut}</option>`).join('');
    }

    // Empresas para edición
    const editEmpresaSelect = document.getElementById('editEmpresaSelect');
    if (editEmpresaSelect) {
        editEmpresaSelect.innerHTML = '<option value="">Seleccione una empresa</option>' +
            state.empresas.map(e => `<option value="${e.id}">${e.nombre}</option>`).join('');
    }

    // Profesores para edición
    const editProfesorSelect = document.getElementById('editProfesorSupervisorId');
    if (editProfesorSelect) {
        editProfesorSelect.innerHTML = '<option value="">Seleccione un profesor</option>' +
            state.profesores.map(p => `<option value="${p.id}">${p.nombreCompleto}</option>`).join('');
    }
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

        // Mostrar/ocultar botones de agregar según rol
        updateAddButtonsVisibility();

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
    const btnAgregarJefe = document.getElementById('btnAgregarJefe');

    if (!empresaId) {
        jefeSelect.disabled = true;
        if (btnAgregarJefe) btnAgregarJefe.disabled = true;
        jefeSelect.innerHTML = '<option value="">Primero seleccione una empresa</option>';
        return;
    }

    try {
        const jefes = await fetchJefesDirectos(parseInt(empresaId));
        jefeSelect.disabled = false;
        if (btnAgregarJefe) btnAgregarJefe.disabled = false;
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

function updateAddButtonsVisibility() {
    const isProfesor = state.currentUser && state.currentUser.rol === 'PROFESOR';
    const buttons = document.querySelectorAll('button[onclick*="Modal"]');
    
    buttons.forEach(btn => {
        if (btn.onclick && btn.onclick.toString().includes('Modal')) {
            btn.style.display = isProfesor ? 'block' : 'none';
        }
    });
    
    // También ocultar botones específicos
    const btnAgregarEstudiante = document.querySelector('button[onclick="abrirModalEstudiante()"]');
    const btnAgregarProfesor = document.querySelector('button[onclick="abrirModalProfesor()"]');
    const btnAgregarEmpresa = document.querySelector('button[onclick="abrirModalEmpresa()"]');
    const btnAgregarJefe = document.getElementById('btnAgregarJefe');
    
    if (btnAgregarEstudiante) btnAgregarEstudiante.style.display = isProfesor ? 'block' : 'none';
    if (btnAgregarProfesor) btnAgregarProfesor.style.display = isProfesor ? 'block' : 'none';
    if (btnAgregarEmpresa) btnAgregarEmpresa.style.display = isProfesor ? 'block' : 'none';
    if (btnAgregarJefe) btnAgregarJefe.style.display = isProfesor ? 'block' : 'none';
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
    document.getElementById('closeEditModal').addEventListener('click', closeEditModal);

    // Close modal on background click
    document.getElementById('detalleModal').addEventListener('click', (e) => {
        if (e.target.id === 'detalleModal') {
            closeDetalleModal();
        }
    });

    document.getElementById('editModal').addEventListener('click', (e) => {
        if (e.target.id === 'editModal') {
            closeEditModal();
        }
    });

    // Edit form submit
    document.getElementById('editForm').addEventListener('submit', handleEditFormSubmit);

    // Edit empresa select change
    document.getElementById('editEmpresaSelect').addEventListener('change', (e) => {
        handleEditEmpresaChange(parseInt(e.target.value));
    });

    // Edit descripción character counter
    document.getElementById('editDescripcionActividades').addEventListener('input', (e) => {
        const counter = document.getElementById('editCharCounter');
        counter.textContent = `${e.target.value.length} / 50 caracteres mínimos`;
    });

    // Formularios de creación de entidades
    document.getElementById('formEstudiante').addEventListener('submit', handleCrearEstudiante);
    document.getElementById('formEmpresa').addEventListener('submit', handleCrearEmpresa);
    document.getElementById('formProfesor').addEventListener('submit', handleCrearProfesor);
    document.getElementById('formJefeDirecto').addEventListener('submit', handleCrearJefeDirecto);

    // Cerrar modales al hacer clic en el fondo
    document.getElementById('modalEstudiante').addEventListener('click', (e) => {
        if (e.target.id === 'modalEstudiante') cerrarModalEstudiante();
    });
    document.getElementById('modalEmpresa').addEventListener('click', (e) => {
        if (e.target.id === 'modalEmpresa') cerrarModalEmpresa();
    });
    document.getElementById('modalProfesor').addEventListener('click', (e) => {
        if (e.target.id === 'modalProfesor') cerrarModalProfesor();
    });
    document.getElementById('modalJefeDirecto').addEventListener('click', (e) => {
        if (e.target.id === 'modalJefeDirecto') cerrarModalJefeDirecto();
    });

    // Habilitar botón de agregar jefe cuando se selecciona una empresa
    document.getElementById('empresaSelect').addEventListener('change', (e) => {
        const btnAgregarJefe = document.getElementById('btnAgregarJefe');
        btnAgregarJefe.disabled = !e.target.value;
    });
});

// ========================================
// API Calls - Crear Entidades
// ========================================
async function crearEstudiante(data) {
    const response = await fetch(`${API_BASE}/estudiantes`, {
        method: 'POST',
        headers: getAuthHeaders(),
        body: JSON.stringify(data)
    });

    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Error al crear estudiante');
    }

    return await response.json();
}

async function crearEmpresa(data) {
    const response = await fetch(`${API_BASE}/empresas`, {
        method: 'POST',
        headers: getAuthHeaders(),
        body: JSON.stringify(data)
    });

    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Error al crear empresa');
    }

    return await response.json();
}

async function crearProfesor(data) {
    const response = await fetch(`${API_BASE}/profesores`, {
        method: 'POST',
        headers: getAuthHeaders(),
        body: JSON.stringify(data)
    });

    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Error al crear profesor');
    }

    return await response.json();
}

async function crearJefeDirecto(data) {
    const response = await fetch(`${API_BASE}/jefes-directos`, {
        method: 'POST',
        headers: getAuthHeaders(),
        body: JSON.stringify(data)
    });

    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Error al crear jefe directo');
    }

    return await response.json();
}

// ========================================
// Modal Functions - Estudiante
// ========================================
function abrirModalEstudiante() {
    document.getElementById('modalEstudiante').classList.add('active');
}

function cerrarModalEstudiante() {
    document.getElementById('modalEstudiante').classList.remove('active');
    document.getElementById('formEstudiante').reset();
}

async function handleCrearEstudiante(e) {
    e.preventDefault();

    const data = {
        nombreCompleto: document.getElementById('estNombreCompleto').value,
        rut: document.getElementById('estRut').value,
        carrera: document.getElementById('estCarrera').value,
        email: document.getElementById('estEmail').value,
        telefono: document.getElementById('estTelefono').value || null,
        direccion: document.getElementById('estDireccion').value || null
    };

    try {
        const nuevoEstudiante = await crearEstudiante(data);
        showToast('Estudiante creado exitosamente', 'success');
        
        // Recargar estudiantes y actualizar select
        state.estudiantes = await fetchEstudiantes();
        populateSelects();
        
        // Seleccionar el nuevo estudiante
        document.getElementById('estudianteId').value = nuevoEstudiante.id;
        
        cerrarModalEstudiante();
    } catch (error) {
        showToast(error.message, 'error');
    }
}

// ========================================
// Modal Functions - Empresa
// ========================================
function abrirModalEmpresa() {
    document.getElementById('modalEmpresa').classList.add('active');
}

function cerrarModalEmpresa() {
    document.getElementById('modalEmpresa').classList.remove('active');
    document.getElementById('formEmpresa').reset();
}

async function handleCrearEmpresa(e) {
    e.preventDefault();

    const data = {
        nombre: document.getElementById('empNombre').value,
        direccion: document.getElementById('empDireccion').value,
        telefono: document.getElementById('empTelefono').value,
        email: document.getElementById('empEmail').value || null,
        rubro: document.getElementById('empRubro').value || null,
        descripcion: document.getElementById('empDescripcion').value || null
    };

    try {
        const nuevaEmpresa = await crearEmpresa(data);
        showToast('Empresa creada exitosamente', 'success');
        
        // Recargar empresas y actualizar select
        state.empresas = await fetchEmpresas();
        populateSelects();
        
        // Seleccionar la nueva empresa
        document.getElementById('empresaSelect').value = nuevaEmpresa.id;
        
        // Cargar jefes directos de la nueva empresa
        await handleEmpresaChange({ target: { value: nuevaEmpresa.id } });
        
        cerrarModalEmpresa();
    } catch (error) {
        showToast(error.message, 'error');
    }
}

// ========================================
// Modal Functions - Profesor
// ========================================
function abrirModalProfesor() {
    document.getElementById('modalProfesor').classList.add('active');
}

function cerrarModalProfesor() {
    document.getElementById('modalProfesor').classList.remove('active');
    document.getElementById('formProfesor').reset();
}

async function handleCrearProfesor(e) {
    e.preventDefault();

    const data = {
        nombreCompleto: document.getElementById('profNombreCompleto').value,
        especialidad: document.getElementById('profEspecialidad').value || null,
        email: document.getElementById('profEmail').value,
        telefono: document.getElementById('profTelefono').value || null,
        departamento: document.getElementById('profDepartamento').value || null
    };

    try {
        const nuevoProfesor = await crearProfesor(data);
        showToast('Profesor creado exitosamente', 'success');
        
        // Recargar profesores y actualizar select
        state.profesores = await fetchProfesores();
        populateSelects();
        
        // Seleccionar el nuevo profesor
        document.getElementById('profesorSupervisorId').value = nuevoProfesor.id;
        
        cerrarModalProfesor();
    } catch (error) {
        showToast(error.message, 'error');
    }
}

// ========================================
// Modal Functions - Jefe Directo
// ========================================
function abrirModalJefeDirecto() {
    const empresaId = document.getElementById('empresaSelect').value;
    if (!empresaId) {
        showToast('Primero debe seleccionar una empresa', 'error');
        return;
    }

    // Poblar select de empresas en el modal
    const jefeEmpresaSelect = document.getElementById('jefeEmpresaId');
    jefeEmpresaSelect.innerHTML = '<option value="">Seleccione una empresa</option>' +
        state.empresas.map(e => `<option value="${e.id}">${e.nombre}</option>`).join('');
    jefeEmpresaSelect.value = empresaId;
    
    document.getElementById('modalJefeDirecto').classList.add('active');
}

function cerrarModalJefeDirecto() {
    document.getElementById('modalJefeDirecto').classList.remove('active');
    document.getElementById('formJefeDirecto').reset();
}

async function handleCrearJefeDirecto(e) {
    e.preventDefault();

    const empresaId = parseInt(document.getElementById('jefeEmpresaId').value);
    const data = {
        nombreCompleto: document.getElementById('jefeNombreCompleto').value,
        cargo: document.getElementById('jefeCargo').value,
        email: document.getElementById('jefeEmail').value,
        telefono: document.getElementById('jefeTelefono').value,
        empresa: { id: empresaId }
    };

    try {
        const nuevoJefe = await crearJefeDirecto(data);
        showToast('Jefe directo creado exitosamente', 'success');
        
        // Recargar jefes directos de la empresa
        const jefes = await fetchJefesDirectos(empresaId);
        const jefeSelect = document.getElementById('jefeDirectoId');
        jefeSelect.innerHTML = '<option value="">Seleccione un jefe directo</option>' +
            jefes.map(j => `<option value="${j.id}">${j.nombreCompleto} - ${j.cargo}</option>`).join('');
        
        // Seleccionar el nuevo jefe directo
        jefeSelect.value = nuevoJefe.id;
        
        cerrarModalJefeDirecto();
    } catch (error) {
        showToast(error.message, 'error');
    }
}

// Make functions available globally
window.showPracticaDetail = showPracticaDetail;
window.closeDetalleModal = closeDetalleModal;
window.confirmarEliminar = confirmarEliminar;
window.abrirEditarPractica = abrirEditarPractica;
window.closeEditModal = closeEditModal;
window.abrirModalEstudiante = abrirModalEstudiante;
window.cerrarModalEstudiante = cerrarModalEstudiante;
window.abrirModalEmpresa = abrirModalEmpresa;
window.cerrarModalEmpresa = cerrarModalEmpresa;
window.abrirModalProfesor = abrirModalProfesor;
window.cerrarModalProfesor = cerrarModalProfesor;
window.abrirModalJefeDirecto = abrirModalJefeDirecto;
window.cerrarModalJefeDirecto = cerrarModalJefeDirecto;
