-- Crear la base de datos si no existe
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = N'gestor_de_tareas')
BEGIN
    CREATE DATABASE gestor_de_tareas;
END
GO

USE gestor_de_tareas;
GO

-- Tabla asignatura
IF OBJECT_ID(N'dbo.asignatura', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.asignatura (
        id INT IDENTITY(1,1) PRIMARY KEY,
        nombre NVARCHAR(100) NOT NULL
    );
END
GO

-- Tabla tarea con llave foránea hacia asignatura
IF OBJECT_ID(N'dbo.tarea', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.tarea (
        id INT IDENTITY(1,1) PRIMARY KEY,
        nombre NVARCHAR(150) NOT NULL,
        fecha_entrega DATE NOT NULL,
        completada BIT NOT NULL DEFAULT 0,
        asignatura_id INT NOT NULL,
        CONSTRAINT FK_tarea_asignatura FOREIGN KEY (asignatura_id)
            REFERENCES dbo.asignatura(id)
            ON DELETE CASCADE
    );
END
GO