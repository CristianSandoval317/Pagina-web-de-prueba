document.addEventListener('DOMContentLoaded', function() {

    function loadUserImage(div, userId) {
        const imageUrl = `/images/usuarios/${userId}.png`;
        const img = new Image();
        img.src = imageUrl;

        img.onload = () => {
            console.log(`Imagen cargada para usuario ${userId}`);

            // IMPORTANTE: Primero eliminar las clases de gradiente
            div.classList.remove('bg-larse', 'bg-primary', 'bg-secondary');

            // Luego establecer la imagen de fondo
            div.style.backgroundImage = `url('${imageUrl}')`;
            div.style.backgroundSize = 'cover';
            div.style.backgroundPosition = 'center';
            div.style.backgroundRepeat = 'no-repeat';

            // Ocultar contenido interno (iconos)
            const children = div.children;
            for (let i = 0; i < children.length; i++) {
                children[i].style.display = 'none';
            }

            console.log('Imagen establecida correctamente:', imageUrl);
        };

        img.onerror = () => {
            console.log(`No hay imagen para usuario ${userId}, mostrando icono de persona`);

            // IMPORTANTE: Limpiar completamente la imagen de fondo
            div.style.backgroundImage = '';
            div.style.backgroundSize = '';
            div.style.backgroundPosition = '';
            div.style.backgroundRepeat = '';

            // Asegurar que las clases de color estén presentes
            if (!div.classList.contains('bg-larse') &&
                !div.classList.contains('bg-primary') &&
                !div.classList.contains('bg-secondary')) {
                // Agregar clase por defecto basada en el tipo de usuario
                if (div.classList.contains('avatar-founder')) {
                    div.classList.add('bg-larse');
                } else if (div.parentElement.classList.contains('researcher-avatar')) {
                    div.classList.add('bg-primary');
                } else {
                    div.classList.add('bg-secondary'); // fallback para estudiantes
                }
            }

            // Mostrar icono de persona
            const children = div.children;
            for (let i = 0; i < children.length; i++) {
                children[i].style.display = 'flex';
            }
        };
    }

    // Cargar imágenes para todos los avatares al iniciar
    document.querySelectorAll('.avatar-circle[data-user-id]').forEach(div => {
        const userId = div.getAttribute('data-user-id');
        if(userId && userId !== 'null') {
            console.log(`Cargando imagen para usuario: ${userId}`, div);
            loadUserImage(div, userId);
        }
    });

    // Manejar el modal
    const userDetailsModal = document.getElementById('userDetailsModal');
    userDetailsModal.addEventListener('show.bs.modal', function (event) {
        const button = event.relatedTarget;
        const userId = button.getAttribute('data-user-id');

        if (!userId) {
            console.error('No user ID found');
            return;
        }

        const avatarDiv = document.getElementById('userAvatar');

        // Limpiar avatar del modal primero
        avatarDiv.style.backgroundImage = '';
        avatarDiv.style.backgroundSize = '';
        avatarDiv.style.backgroundPosition = '';
        avatarDiv.classList.remove('bg-larse', 'bg-primary', 'bg-secondary');
        avatarDiv.classList.add('bg-primary'); // Color por defecto para modal

        // Mostrar icono temporalmente
        const icon = avatarDiv.querySelector('i');
        if (icon) {
            icon.style.display = 'flex';
            icon.className = 'bi bi-person-fill';
            icon.style.fontSize = '2.5rem';
        }

        // Cargar datos del usuario
        fetch('/usuarios/detalle/' + userId)
            .then(response => {
                if (!response.ok) {
                    throw new Error('Network response was not ok');
                }
                return response.json();
            })
            .then(data => {
                // Actualizar información básica
                document.getElementById('userName').textContent =
                    (data.nombres || '') + ' ' + (data.apPaterno || '');
                document.getElementById('userFormation').textContent = data.formacion || '';

                // Biografía
                document.getElementById('userBio').textContent =
                    data.biografia || 'Biografía no disponible.';

                // Educación
                const educationContainer = document.getElementById('userEducation');
                educationContainer.innerHTML = '';
                if (data.educacion && data.educacion.length > 0) {
                    data.educacion.forEach(edu => {
                        const p = document.createElement('p');
                        p.className = 'text-muted small mb-1';
                        p.textContent = `${edu.titulo || ''} - ${edu.institucion || ''} (${edu.anio || ''})`;
                        educationContainer.appendChild(p);
                    });
                } else {
                    educationContainer.innerHTML = '<p class="text-muted small">Información no disponible.</p>';
                }

                // Contacto (Email)
                if(data.email){
                    document.getElementById('userContactEmail').textContent = data.email;
                    document.getElementById('userEmail').href = 'mailto:' + data.email;
                    document.getElementById('userEmail').style.display = 'block';
                } else {
                    document.getElementById('userEmail').style.display = 'none';
                }

                // LinkedIn (NUEVO)
                const linkedinBtn = document.getElementById('linkedinBtn');
                if (data.linkedin && data.linkedin.trim() !== '') {
                    linkedinBtn.href = data.linkedin;
                    linkedinBtn.style.display = 'block';
                } else {
                    linkedinBtn.href = '#';
                    linkedinBtn.style.display = 'none';
                }

                // Configurar avatar del modal
                avatarDiv.setAttribute('data-user-id', userId);

                // Cargar imagen para el modal
                loadUserImage(avatarDiv, userId);
            })
            .catch(err => {
                console.error('Error fetching user details:', err);
                document.getElementById('userBio').textContent = 'Error al cargar la información del usuario.';
            });
    });

    // Limpiar modal cuando se cierre
    userDetailsModal.addEventListener('hidden.bs.modal', function () {
        const avatarDiv = document.getElementById('userAvatar');
        avatarDiv.style.backgroundImage = '';
        avatarDiv.style.backgroundSize = '';
        avatarDiv.style.backgroundPosition = '';
        avatarDiv.classList.remove('bg-larse', 'bg-primary', 'bg-secondary');
        avatarDiv.classList.add('bg-primary');

        // Mostrar icono por defecto
        const icon = avatarDiv.querySelector('i');
        if (icon) {
            icon.style.display = 'flex';
            icon.className = 'bi bi-person-fill';
            icon.style.fontSize = '2.5rem';
        }
    });

});