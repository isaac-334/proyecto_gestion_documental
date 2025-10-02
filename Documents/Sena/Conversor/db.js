// db.js: Módulo de conexión a la base de datos
const mysql = require('mysql2');
require('dotenv').config(); // Cargar variables de entorno del archivo .env

// Configuración de la conexión a MySQL
const connection = mysql.createPool({
    host: process.env.DB_HOST,
    user: process.env.DB_USER,
    password: process.env.DB_PASSWORD,
    database: process.env.DB_NAME,
    waitForConnections: true,
    connectionLimit: 10,
    queueLimit: 0
}).promise(); // Usamos .promise() para poder usar async/await

// Exportar la conexión para que pueda ser utilizada por server.js
module.exports = connection;


