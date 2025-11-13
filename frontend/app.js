// Configuración de la API
const API_URL = 'http://localhost:8095/api/motos';

// Elementos del DOM
const motosList = document.getElementById('motosList');
const loading = document.getElementById('loading');
const noMotos = document.getElementById('noMotos');
const motoForm = document.getElementById('motoForm');
const editModal = document.getElementById('editModal');
const editForm = document.getElementById('editForm');
const closeModal = document.querySelector('.close');

// ===== FUNCIONES PRINCIPALES =====

// Cargar todas las motos al iniciar
document.addEventListener('DOMContentLoaded', function() {
    cargarTodasMotos();
});

// Cargar todas las motos
async function cargarTodasMotos() {
    try {
        mostrarLoading();
        const response = await fetch(API_URL);
        
        if (!response.ok) {
            throw new Error('Error al cargar las motos');
        }
        
        const motos = await response.json();
        mostrarMotos(motos);
        
    } catch (error) {
        console.error('Error:', error);
        mostrarError('Error al cargar las motos. Verifica que el backend esté ejecutándose.');
    }
}

// Buscar motos por marca
async function buscarPorMarca() {
    const marca = document.getElementById('searchMarca').value.trim();
    
    if (!marca) {
        cargarTodasMotos();
        return;
    }
    
    try {
        mostrarLoading();
        const response = await fetch(`${API_URL}/buscar/marca?marca=${encodeURIComponent(marca)}`);
        
        if (!response.ok) {
            throw new Error('Error en la búsqueda');
        }
        
        const motos = await response.json();
        mostrarMotos(motos);
        
    } catch (error) {
        console.error('Error:', error);
        mostrarError('Error en la búsqueda');
    }
}

// Mostrar motos en la lista
function mostrarMotos(motos) {
    loading.style.display = 'none';
    
    if (!motos || motos.length === 0) {
        noMotos.style.display = 'block';
        motosList.innerHTML = '';
        return;
    }
    
    noMotos.style.display = 'none';
    
    motosList.innerHTML = motos.map(moto => `
        <div class="moto-card">
            <div class="moto-marca">${escapeHtml(moto.marca)}</div>
            <div class="moto-modelo">${escapeHtml(moto.modelo)}</div>
            <div class="moto-precio">$${formatearPrecio(moto.precio)}</div>
            <div class="moto-cilindraje">${moto.cilindraje} cc</div>
            <div class="moto-actions">
                <button class="btn btn-edit" onclick="editarMoto(${moto.id})">✏️ Editar</button>
                <button class="btn btn-danger" onclick="eliminarMoto(${moto.id})">🗑️ Eliminar</button>
            </div>
        </div>
    `).join('');
}

// Agregar nueva moto
motoForm.addEventListener('submit', async function(event) {
    event.preventDefault();
    
    const nuevaMoto = {
        marca: document.getElementById('marca').value.trim(),
        modelo: document.getElementById('modelo').value.trim(),
        precio: parseFloat(document.getElementById('precio').value),
        cilindraje: parseInt(document.getElementById('cilindraje').value)
    };
    
    // Validaciones básicas
    if (!nuevaMoto.marca || !nuevaMoto.modelo || !nuevaMoto.precio || !nuevaMoto.cilindraje) {
        alert('Por favor, completa todos los campos');
        return;
    }
    
    if (nuevaMoto.precio <= 0 || nuevaMoto.cilindraje <= 0) {
        alert('El precio y cilindraje deben ser mayores a 0');
        return;
    }
    
    try {
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(nuevaMoto)
        });
        
        if (!response.ok) {
            throw new Error('Error al crear la moto');
        }
        
        // Limpiar formulario y recargar lista
        motoForm.reset();
        cargarTodasMotos();
        mostrarMensaje('Moto agregada exitosamente!', 'exito');
        
    } catch (error) {
        console.error('Error:', error);
        mostrarMensaje('Error al agregar la moto', 'error');
    }
});

// Editar moto - Abrir modal
async function editarMoto(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`);
        
        if (!response.ok) {
            throw new Error('Error al cargar la moto');
        }
        
        const moto = await response.json();
        
        // Llenar formulario de edición
        document.getElementById('editId').value = moto.id;
        document.getElementById('editMarca').value = moto.marca;
        document.getElementById('editModelo').value = moto.modelo;
        document.getElementById('editPrecio').value = moto.precio;
        document.getElementById('editCilindraje').value = moto.cilindraje;
        
        // Mostrar modal
        editModal.style.display = 'block';
        
    } catch (error) {
        console.error('Error:', error);
        mostrarMensaje('Error al cargar la moto para editar', 'error');
    }
}

// Actualizar moto
editForm.addEventListener('submit', async function(event) {
    event.preventDefault();
    
    const motoActualizada = {
        marca: document.getElementById('editMarca').value.trim(),
        modelo: document.getElementById('editModelo').value.trim(),
        precio: parseFloat(document.getElementById('editPrecio').value),
        cilindraje: parseInt(document.getElementById('editCilindraje').value)
    };
    
    const id = document.getElementById('editId').value;
    
    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(motoActualizada)
        });
        
        if (!response.ok) {
            throw new Error('Error al actualizar la moto');
        }
        
        // Cerrar modal y recargar lista
        editModal.style.display = 'none';
        cargarTodasMotos();
        mostrarMensaje('Moto actualizada exitosamente!', 'exito');
        
    } catch (error) {
        console.error('Error:', error);
        mostrarMensaje('Error al actualizar la moto', 'error');
    }
});

// Eliminar moto
async function eliminarMoto(id) {
    if (!confirm('¿Estás seguro de que quieres eliminar esta moto?')) {
        return;
    }
    
    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: 'DELETE'
        });
        
        if (!response.ok) {
            throw new Error('Error al eliminar la moto');
        }
        
        cargarTodasMotos();
        mostrarMensaje('Moto eliminada exitosamente!', 'exito');
        
    } catch (error) {
        console.error('Error:', error);
        mostrarMensaje('Error al eliminar la moto', 'error');
    }
}

// ===== FUNCIONES AUXILIARES =====

function mostrarLoading() {
    loading.style.display = 'block';
    noMotos.style.display = 'none';
    motosList.innerHTML = '';
}

function mostrarError(mensaje) {
    loading.style.display = 'none';
    motosList.innerHTML = `
        <div class="no-motos">
            <p style="color: var(--color-peligro);">${mensaje}</p>
            <button class="btn btn-secondary" onclick="cargarTodasMotos()">Reintentar</button>
        </div>
    `;
}

function mostrarMensaje(mensaje, tipo) {
    // Crear elemento de mensaje
    const mensajeDiv = document.createElement('div');
    mensajeDiv.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        padding: 15px 20px;
        border-radius: 8px;
        color: white;
        font-weight: bold;
        z-index: 10000;
        animation: slideIn 0.3s ease;
    `;
    
    if (tipo === 'exito') {
        mensajeDiv.style.backgroundColor = 'var(--color-exito)';
    } else {
        mensajeDiv.style.backgroundColor = 'var(--color-peligro)';
    }
    
    mensajeDiv.textContent = mensaje;
    document.body.appendChild(mensajeDiv);
    
    // Remover después de 3 segundos
    setTimeout(() => {
        mensajeDiv.remove();
    }, 3000);
}

function formatearPrecio(precio) {
    return new Intl.NumberFormat('es-CO').format(precio);
}

function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

// ===== EVENT LISTENERS =====

// Cerrar modal al hacer clic en la X
closeModal.addEventListener('click', function() {
    editModal.style.display = 'none';
});

// Cerrar modal al hacer clic fuera
window.addEventListener('click', function(event) {
    if (event.target === editModal) {
        editModal.style.display = 'none';
    }
});

// Animación CSS para mensajes
const style = document.createElement('style');
style.textContent = `
    @keyframes slideIn {
        from { transform: translateX(100%); opacity: 0; }
        to { transform: translateX(0); opacity: 1; }
    }
`;
document.head.appendChild(style);