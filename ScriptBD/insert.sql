-- ============================================
-- 1. USUARIOS
-- ============================================
INSERT INTO usuarios
(email, linkedin, contrasena_hash, nombres, ap_paterno, ap_materno, tipo, telefono, biografia, formacion, activo, aprobado, use_tip)
VALUES

('josecastrocad@aragon.unam.mx', 'https://www.linkedin.com/in/jos%C3%A9-daniel-castro-d%C3%ADaz/',
 'hash_admin', 'José Daniel', 'Castro', 'Díaz', 'ACADEMICO', '555-1234',
 'Fundador del laboratorio con 5 años de experiencia como academico investigador',
 'Doctor en Ingeniería Eléctrica', TRUE, TRUE, 'ADMIN'),

('arturoaguilar.sn@example.com', 'https://www.linkedin.com/in/arturo-aguilar',
 'hash_admin3', 'Arturo', 'Aguilar', NULL, 'ACADEMICO', '555-1234',
 'Académico', 'Doctor en Ciencias de la Ingeneria Mecanica', TRUE, TRUE, 'ADMIN'),

('axel.sn@example.com', 'https://www.linkedin.com/in/axel-sandoval',
 'hash_admin2', 'Axel', 'Sandoval', NULL, 'FUNDADOR', '555-1234',
 'Director Fundador', 'Ingeniería Mecánica', TRUE, TRUE, 'ADMIN'),

('eresto08@gmail.com', 'https://www.linkedin.com/in/ernesto-contreras',
 '$2a$10$1hYAThLUstET/yTnCllK.e4/ISXT2GT03tO94eKpKCA0TPmJhtVrK',
 'Ernesto', 'Contreras', 'Emigdio', 'INVESTIGADOR', '555-1234',
 'Asesor de tesistas', 'Ingeniería en Computación', TRUE, TRUE, 'ADMIN'),

('diego.ha@example.com', 'https://www.linkedin.com/in/diego-hernandez-aquino',
 'hash_ejemplo', 'Diego', 'Hernández', 'Aquino', 'FUNDADOR', '555-1001',
 'Rama de estudio control y autm', 'Ingeniería Eléctrica Electrónica', TRUE, TRUE, 'EDIT'),

('ana.vg@example.com', 'https://www.linkedin.com/in/ana-varela-garcia',
 'hash_ejemplo', 'Ana', 'Varela', 'García', 'FUNDADOR', '555-1002',
 'Gestión Mecánica', 'Ingeniería Eléctrica Electrónica', TRUE, TRUE, 'EDIT'),

('mauricio.bm@example.com', 'https://www.linkedin.com/in/mauricio-bobadilla-montes',
 'hash_ejemplo', 'Mauricio', 'Bobadilla', 'Montes', 'FUNDADOR', '555-1003',
 'Rama de Control y Automatización', 'Ingeniería Eléctrica Electrónica', TRUE, TRUE, 'EDIT'),

('juan.rrp@example.com', 'https://www.linkedin.com/in/juan-roberto-reyes-perez',
 'hash_ejemplo', 'Juan Roberto', 'Reyes', 'Pérez', 'FUNDADOR', '555-1004',
 'Rama de diseño mecánico', 'Ingeniería Eléctrica Electrónica', TRUE, TRUE, 'EDIT'),

('alejandro.rs@example.com', 'https://www.linkedin.com/in/alejandro-rico-solis',
 'hash_ejemplo', 'Alejandro', 'Rico', 'Solís', 'FUNDADOR', '555-2002',
 'Rama de diseño mecánico y control', 'Ingeniería Mecánica', TRUE, TRUE, 'EDIT'),

('marco.fm@example.com', 'https://www.linkedin.com/in/marco-frias-mendez',
 'hash_ejemplo', 'Marco', 'Frías', 'Méndez', 'FUNDADOR', '555-2001',
 'Rama de potencia', 'Ingeniería Eléctrica Electrónica', TRUE, TRUE, 'EDIT'),

('yael.rs@example.com', 'https://www.linkedin.com/in/yael-gonzalez',
 'hash_ejemplo', 'Yael', 'González', '.', 'FUNDADOR', '555-2002',
 'Rama de diseño mecánico y control', 'Ingeniería Eléctrica Electrónica', TRUE, TRUE, 'EDIT'),
 
  ('hector.fm@example.com', 'https://www.linkedin.com/in/hector-perez-alba',
 'hash_ejemplo', 'Héctor', 'Pérez', 'Alba', 'FUNDADOR', '555-2001',
 'Rama de potencia', 'Ingeniería Eléctrica Electrónica', TRUE, TRUE, 'EDIT'),

('juan.rp2@example.com', 'https://www.linkedin.com/in/juan-roberto-reyes-estudiante',
 'hash_ejemplo', 'Juan Roberto', 'Reyes', 'Pérez',
 'ESTUDIANTE', '555-1004', NULL, 'Estudiante de Ingeniería en Electrónica - UNAM', TRUE, TRUE, 'READ'),

('carla.ml@example.com', 'https://www.linkedin.com/in/carla-morales-lopez',
 'hash_ejemplo', 'Carla', 'Morales', 'López',
 'ESTUDIANTE', '555-2003', NULL, 'Estudiante de Ingeniería en Eléctrica - UNAM', TRUE, TRUE, 'READ'),

('ricardo.gt@example.com', 'https://www.linkedin.com/in/ricardo-gutierrez-torres',
 'hash_ejemplo', 'Ricardo', 'Gutiérrez', 'Torres',
 'ESTUDIANTE', '555-2004', NULL, 'Estudiante de Ingeniería en Mecánica - UNAM', TRUE, TRUE, 'READ');

-- ============================================
-- 2. ESPECIALIDADES
-- ============================================
INSERT INTO especialidades (id_usuario, especialidad) VALUES

    (1, 'Automatización Avanzada'),
    (1, 'Control No Lineal'),

    (2, 'Ejemplo de especialidad'),
    (2, 'Ejemplo de especialidad'),

    (3, 'Automatización Avanzada'),
    (3, 'Control No Lineal'),

    (4, 'Inteligencia Artificial'),
    (4, 'Machine Learning'),

    (5, 'Sistemas Embebidos'),
    (5, 'Control Automático'),

    (6, 'Control PID'),
    (6, 'Electrónica de Potencia'),

    (7, 'Diseño Mecánico'),
    (7, 'Análisis Estructural'),

    (8, 'Robótica Industrial'),
    (8, 'PLC y Automatización'),

    (9, 'Modelado CAD'),
    (9, 'Simulación Mecánica'),

    (10, 'Sistemas de Control'),
    (10, 'Diseño Mecánico Computarizado'),

    (11, 'Desarrollo Web'),
    (11, 'Sistemas Embebidos'),

    (12, 'Electrónica Analógica'),
    (12, 'Diseño PCB'),

    (13, 'Circuitos Eléctricos'),
    (13, 'Control Eléctrico'),

    (14, 'CAD 3D'),
    (14, 'Prototipado Mecánico');


-- ============================================
-- 3. EDUCACIÓN
-- ============================================
INSERT INTO educacion (id_usuario, grado, institucion, anio) VALUES
-- José Daniel Castro (id=1)
(1, 'Doctorado en Ingeniería Mecánica', 'UNAM', 2018),

(2, 'Ingeniero', 'UNAM', 2018),

(3, 'Doctorado en Ingeniería Mecánica', 'UNAM', 2018),

(4, 'Ingeniería en Computación', 'UNAM', 2019),

(5, 'Ingeniería Eléctrica', 'UNAM', 2016),

(6, 'Ingeniería Mecánica', 'UNAM', 2019),

(7, 'Ingeniería Mecánica', 'UNAM', 2018),

(8, 'Ingeniería Mecánica', 'UNAM', 2018),

(9, 'Ingeniería Mecánica', 'UNAM', 2019),

(10, 'Ingeniería en Computación (en curso)', 'UNAM', 2026),

(11, 'Ingeniería en Electrónica (en curso)', 'UNAM', 2025),

(12, 'Ingeniería Eléctrica (en curso)', 'UNAM', 2025),

(13, 'Ingeniería Mecánica (en curso)', 'UNAM', 2025),

(14, 'Ingeniería Mecánica (en curso)', 'UNAM', 2025);


-- ============================================
-- 4. PROYECTOS
-- ============================================
INSERT INTO proyectos
(titulo, categoria, descripcion_corta, descripcion_larga, objetivo, tecnologias, equipo, duracion,
 estado, porcentaje_avance, logros, desafios, imagen_principal, fecha_publicacion, pdf_url, autor_id)
VALUES
    (
        'Automatización Avanzada con PLC ControlLogix de Allen Bradley',
        'Automatización',
        'En el edificio L3 de la FES Aragón, LARSE contribuye en la puesta en operación de un laboratorio de proyectos de automatización aplicada a procesos industriales.',
        '',
        'Aumentar precisión de auto ajuste en 10-15%.',
        JSON_ARRAY('Escalera', 'TensorFlow', 'OpenCV'),
        JSON_ARRAY('Ana Varela', 'Juan Reyes'),
        '12 meses',
        'EN_DESARROLLO',
        96.00,
        JSON_ARRAY('AUC 0.89', 'Curva ROC estable'),
        JSON_ARRAY('Balanceo de clases', 'Privacidad'),
        '/images/proyectos/1/principal.png',
        CURDATE(),
        NULL,
        5
    ),
    (
        'Estación automatizada para un proceso de llenado',
        'Automatización',
        'Plataforma experimental con un robot manipulador de 5 grados de libertad, bandas transportadoras y un dosificador siendo un proceso automático de llenado de semillas.',
        'Diseño e implementación con monitoreo en tiempo real y gestión de llenado.',
        'Optimizar autoconsumo y resiliencia ante cortes.',
        JSON_ARRAY('MATLAB/Simulink', 'ESP32', 'Modbus', 'BMS'),
        JSON_ARRAY('Héctor Pérez Alba', 'Alejandro Rico'),
        '10 meses',
        'FASE_DE_PRUEBAS',
        72.00,
        JSON_ARRAY('Desperdicio menor al 8%'),
        JSON_ARRAY('Degradación de motores', 'Picos de arranque'),
        '/images/proyectos/2/principal.png',
        CURDATE(),
        NULL,
        4
    ),
    (
        'Robots de 2 grados de libertad Educativos',
        'Robótica',
        'Robots para apoyo educacional.',
        'Integración de visión y aprendizaje reforzado para tareas colaborativas.',
        'Reducir tiempos de ciclo y mejorar seguridad.',
        JSON_ARRAY('ROS', 'Python', 'OpenCV'),
        JSON_ARRAY('Carla Morales', 'Luis Ortega'),
        '9 meses',
        'EN_DESARROLLO',
        91.00,
        JSON_ARRAY('Demostrador funcional en celda'),
        JSON_ARRAY('Calibración', 'Seguridad colaborativa'),
        '/images/proyectos/3/principal.png',
        CURDATE(),
        NULL,
        6
    );


-- ============================================
-- 5. IMÁGENES DE PROYECTOS
-- ============================================
INSERT INTO imagenes_proyecto (proyecto_id, url_imagen, alt_text, caption)
VALUES
    (1, '/images/proyectos/1/1.png', 'Imagen principal del proyecto 1', 'Vista general del proyecto 1'),
    (1, '/images/proyectos/1/2.png', 'Imagen secundaria 1 del proyecto 1', 'Detalle de automatización'),
    (1, '/images/proyectos/1/3.png', 'Imagen secundaria 2 del proyecto 1', 'Otra vista del laboratorio');

INSERT INTO imagenes_proyecto (proyecto_id, url_imagen, alt_text, caption)
VALUES
    (2, '/images/proyectos/2/1.png', 'Imagen principal del proyecto 2', 'Vista general del proyecto 2'),
    (2, '/images/proyectos/2/2.png', 'Imagen secundaria 1 del proyecto 2', 'Detalle del robot manipulador'),
    (2, '/images/proyectos/2/3.png', 'Imagen secundaria 2 del proyecto 2', 'Banda transportadora en acción');

INSERT INTO imagenes_proyecto (proyecto_id, url_imagen, alt_text, caption)
VALUES
    (3, '/images/proyectos/3/1.png', 'Imagen principal del proyecto 3', 'Vista general de los robots educativos'),
    (3, '/images/proyectos/3/2.png', 'Imagen secundaria 1 del proyecto 3', 'Robot en funcionamiento'),
    (3, '/images/proyectos/3/3.png', 'Imagen secundaria 2 del proyecto 3', 'Integración con sensores y visión');


-- ============================================
-- 6. EVENTOS
-- ============================================
INSERT INTO eventos
(titulo, descripcion_corta, descripcion_larga, evento, fecha_eventos, imagen_principal)
VALUES
    ('Visita a la fábrica Megaflux',
     'Visita guiada a las instalaciones de Megaflux.',
     'Estudiantes y profesores del LARSE visitamos la fábrica Megaflux de baterías para autos híbridos y motores eléctricos de alta especialización.',
     'VISITA', '2025-01-10', '/images/eventos/1/portada.png'),

    ('Visita a la Planta de Carbonización Hidrotermal de la CDMX',
     'Recorrido a la planta de carbonización hidrotermal.',
     'Se observaron procesos de tratamiento y aprovechamiento de residuos orgánicos en la CDMX.',
     'VISITA', '2025-01-15', '/images/eventos/2/portada.png'),

    ('Primer visita a la Central Geotermoeléctrica Los Azufres',
     'Visita técnica a la central geotérmica Los Azufres.',
     'Los estudiantes conocieron el funcionamiento del sistema geotermoeléctrico y los procesos de generación de energía.',
     'VISITA', '2025-01-20', '/images/eventos/3/portada.png');


-- ============================================
-- 7. IMÁGENES DE EVENTOS
-- ============================================
INSERT INTO eventos_imagenes (eventos_id, url_imagen, descripcion)
VALUES
    (1, '/images/eventos/1/1.png', 'Recorrido en Megaflux'),
    (1, '/images/eventos/1/2.png', 'Equipo en Megaflux'),
    (1, '/images/eventos/1/3.png', 'Áreas de producción'),
    (1, '/images/eventos/1/4.png', 'Áreas de producción'),
    (2, '/images/eventos/2/1.png', 'Planta de Carbonización CDMX'),
    (3, '/images/eventos/3/1.png', 'Central geotérmica Los Azufres - Imagen 1'),
    (3, '/images/eventos/3/2.png', 'Tuberías geotérmicas - Imagen 2'),
    (3, '/images/eventos/3/3.png', 'Equipo en Los Azufres - Imagen 3');


