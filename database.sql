-- ============================================================================
-- SCRIPT DE CREACIÓN DE BASE DE DATOS
-- Sistema de Contratación de Profesores - UTEQ
-- ============================================================================
-- 
-- INSTRUCCIONES:
-- 1. Abre pgAdmin 4
-- 2. Click derecho en "Databases" > "Create" > "Database"
-- 3. Name: sistema_profesores
-- 4. Owner: postgres
-- 5. Encoding: UTF8
-- 6. Click "Save"
--
-- O simplemente ejecuta este script:
-- ============================================================================

CREATE DATABASE sistema_profesores
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1;

-- ============================================================================
-- ¡LISTO! NO NECESITAS HACER NADA MÁS
-- ============================================================================
--
-- La tabla 'profesores' y todos sus campos serán creados AUTOMÁTICAMENTE
-- por Spring Boot cuando ejecutes la aplicación por primera vez.
--
-- Esto es gracias a la configuración en application.properties:
-- spring.jpa.hibernate.ddl-auto=update
--
-- Spring Boot lee la clase Profesor.java y genera la estructura completa
-- de la base de datos automáticamente.
--
-- ============================================================================

-- ============================================================================
-- DATOS DE PRUEBA (OPCIONALES)
-- ============================================================================
-- Ejecuta estas inserciones DESPUÉS de arrancar la aplicación por primera vez
-- para tener datos de prueba en el sistema.
-- ============================================================================

/*

-- Conéctate primero a la base de datos:
\c sistema_profesores;

-- Ahora inserta los datos de prueba:

INSERT INTO profesores (
    cedula, nombres, apellidos, fecha_nacimiento, email, telefono, direccion,
    titulo_grado, universidad_grado, anio_graduacion, numero_registro_profesional,
    categoria_academica, anos_experiencia, horas_semanales, area_especializacion,
    salario_propuesto, activo, estado_contratacion, fecha_postulacion,
    titulo_maestria, titulo_doctorado
) VALUES 
(
    '0912345678',
    'María Fernanda',
    'González López',
    '1985-03-15',
    'maria.gonzalez@uteq.edu.ec',
    '0998765432',
    'Av. Quito y Los Ríos, Quevedo',
    'Ingeniera en Sistemas',
    'Universidad Técnica Estatal de Quevedo',
    2008,
    'REG-2008-12345',
    'Principal',
    12,
    40,
    'Ingeniería de Software',
    2800.00,
    true,
    'CONTRATADO',
    '2024-01-15',
    'Magíster en Ingeniería de Software',
    'PhD en Computer Science'
),
(
    '0923456789',
    'Carlos Alberto',
    'Ramírez Torres',
    '1990-07-22',
    'carlos.ramirez@uteq.edu.ec',
    '0987654321',
    'Calle 7 de Octubre, Quevedo',
    'Ingeniero en Computación',
    'Escuela Superior Politécnica del Litoral',
    2013,
    'REG-2013-67890',
    'Agregado',
    8,
    30,
    'Redes y Telecomunicaciones',
    2200.00,
    true,
    'CONTRATADO',
    '2024-02-01',
    'Magíster en Redes y Telecomunicaciones',
    NULL
),
(
    '0934567890',
    'Ana Patricia',
    'Mendoza Silva',
    '1992-11-08',
    'ana.mendoza@uteq.edu.ec',
    '0976543210',
    'Cdla. Universitaria, Quevedo',
    'Licenciada en Informática',
    'Universidad Central del Ecuador',
    2015,
    'REG-2015-11223',
    'Auxiliar',
    5,
    20,
    'Desarrollo Web',
    1500.00,
    true,
    'EN_REVISION',
    '2025-05-10',
    NULL,
    NULL
);

*/

-- ============================================================================
-- CONSULTAS ÚTILES PARA VERIFICACIÓN
-- ============================================================================

-- Ver todos los profesores
-- SELECT * FROM profesores ORDER BY id;

-- Ver profesores activos
-- SELECT * FROM profesores WHERE activo = true;

-- Ver profesores por estado
-- SELECT * FROM profesores WHERE estado_contratacion = 'CONTRATADO';

-- Ver profesores por categoría
-- SELECT * FROM profesores WHERE categoria_academica = 'Principal';

-- Contar profesores por estado
-- SELECT estado_contratacion, COUNT(*) as total
-- FROM profesores 
-- GROUP BY estado_contratacion;

-- Ver profesores con doctorado
-- SELECT nombres, apellidos, titulo_doctorado 
-- FROM profesores 
-- WHERE titulo_doctorado IS NOT NULL;

-- Salario promedio por categoría
-- SELECT categoria_academica, 
--        COUNT(*) as cantidad,
--        AVG(salario_propuesto) as salario_promedio,
--        MIN(salario_propuesto) as salario_minimo,
--        MAX(salario_propuesto) as salario_maximo
-- FROM profesores
-- GROUP BY categoria_academica
-- ORDER BY salario_promedio DESC;

-- Ver estructura de la tabla (después de que Spring Boot la cree)
-- \d profesores

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================
