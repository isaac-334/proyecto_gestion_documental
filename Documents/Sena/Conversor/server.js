// server.js: Servicio Web de Registro e Inicio de Sesión
const express = require('express');
const bcrypt = require('bcrypt'); // Librería para hashear contraseñas
const db = require('./db'); // Módulo de conexión a la BD
require('dotenv').config(); // Para usar la variable PORT

const app = express();
const PORT = process.env.PORT || 3000;

// Middleware: Permite a Express procesar datos JSON en el cuerpo de las solicitudes
app.use(express.json());

// ----------------------------------------------------------------------
// RUTA DE REGISTRO (POST /register)
// ----------------------------------------------------------------------
app.post('/register', async (req, res) => {
    // Desestructurar usuario y contraseña del cuerpo de la solicitud
    const { usuario, contrasena } = req.body;

    // Verificar que los datos estén completos (Validación básica)
    if (!usuario || !contrasena) {
        // Retornar un error si faltan campos
        return res.status(400).json({ mensaje: 'Error: Usuario y contraseña son requeridos' });
    }

    try {
        // 1. Hashear la contraseña por seguridad
        // El '10' es el 'saltRounds' (costo del hasheo), un valor estándar
        const hashedPassword = await bcrypt.hash(contrasena, 10);

        // 2. Insertar el nuevo usuario en la base de datos
        const [result] = await db.query(
            'INSERT INTO users (usuario, contrasena) VALUES (?, ?)',
            [usuario, hashedPassword]
        );

        // Retornar respuesta de éxito (Código HTTP 201 Created)
        console.log(`Usuario registrado con ID: ${result.insertId}`);
        res.status(201).json({ mensaje: 'Registro satisfactorio', usuario });

    } catch (error) {
        // Manejar error de usuario duplicado (código SQL 1062 para UNIQUE constraint)
        if (error.errno === 1062) {
            return res.status(409).json({ mensaje: 'Error: El usuario ya está registrado.' });
        }
        // Manejar otros errores del servidor o BD
        console.error('Error al registrar usuario:', error);
        res.status(500).json({ mensaje: 'Error interno del servidor al registrar.' });
    }
});

// ----------------------------------------------------------------------
// RUTA DE INICIO DE SESIÓN (POST /login)
// ----------------------------------------------------------------------
app.post('/login', async (req, res) => {
    const { usuario, contrasena } = req.body;

    // Validación de campos requeridos
    if (!usuario || !contrasena) {
        return res.status(400).json({ mensaje: 'Error en la autenticación: Faltan datos.' });
    }

    try {
        // 1. Buscar el usuario en la base de datos
        const [users] = await db.query('SELECT * FROM users WHERE usuario = ?', [usuario]);
        
        // Comprobar si se encontró el usuario
        if (users.length === 0) {
            // Usuario no encontrado (Error 401: No autorizado)
            return res.status(401).json({ mensaje: 'Error en la autenticación: Usuario no encontrado.' });
        }

        const user = users[0];

        // 2. Comparar la contraseña ingresada con el hash almacenado
        const match = await bcrypt.compare(contrasena, user.contrasena);

        if (match) {
            // Autenticación correcta (Código HTTP 200 OK)
            res.status(200).json({ mensaje: 'Autenticación satisfactoria', usuario: user.usuario });
        } else {
            // Contraseña incorrecta (Error 401: No autorizado)
            res.status(401).json({ mensaje: 'Error en la autenticación: Contraseña incorrecta.' });
        }
    } catch (error) {
        // Manejar errores de la BD
        console.error('Error al intentar iniciar sesión:', error);
        res.status(500).json({ mensaje: 'Error interno del servidor.' });
    }
});

// ----------------------------------------------------------------------
// Inicio del Servidor Express
// ----------------------------------------------------------------------
app.listen(PORT, () => {
    console.log(`Servicio Web corriendo en http://localhost:${PORT}`);
});