DROP TABLE IF EXISTS 'Categoria';

DROP TABLE IF EXISTS 'Cliente';

DROP TABLE IF EXISTS 'DetalleVenta';

DROP TABLE IF EXISTS 'Emprendedor';

DROP TABLE IF EXISTS 'NotaVenta';

DROP TABLE IF EXISTS 'Producto';

/* Create Tables with Primary and Foreign Keys, Check and Unique Constraints */

CREATE TABLE 'Categoria'
(
	'idCategoria' INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
	'nombreCategoria' TEXT NULL,
	'descripcion' TEXT NULL
);

CREATE TABLE 'Cliente'
(
	'idCliente' INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
	'nombreCliente' TEXT NULL,
	'email' TEXT NULL,
	'direccion' TEXT NULL
);

CREATE TABLE 'DetalleVenta'
(
	'idDetalleVenta' INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
	'cantidad' INTEGER NULL,
	'precioUnitario' REAL NULL,
	'subTotal' REAL NULL,
	'idProducto' INTEGER NULL,
	'idNotaVenta' INTEGER NULL,
	CONSTRAINT 'FK_DetalleVenta_NotaVenta' FOREIGN KEY ('idNotaVenta') REFERENCES 'NotaVenta' ('idNotaVenta') ON DELETE No Action ON UPDATE No Action,
	CONSTRAINT 'FK_DetalleVenta_Producto' FOREIGN KEY ('idProducto') REFERENCES 'Producto' ('idProducto') ON DELETE No Action ON UPDATE No Action
);

CREATE TABLE 'Emprendedor'
(
	'idEmprendedor' INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
	'nombrePersona' TEXT NULL,
	'nombreEmpresa' TEXT NULL,
	'logo' TEXT NULL,
	'telefono' NUMERIC NULL,
	'ubicacion' TEXT NULL
);

CREATE TABLE 'NotaVenta'
(
	'idNotaVenta' INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
	'fecha' TEXT NULL,
	'formaPago' TEXT NULL,
	'precioTotal' REAL NULL,
	'idProducto' TEXT NULL,
	'idCliente' INTEGER NULL,
	'idEmprendedor' INTEGER NULL,
	CONSTRAINT 'FK_NotaVenta_Cliente' FOREIGN KEY ('idCliente') REFERENCES 'Cliente' ('idCliente') ON DELETE No Action ON UPDATE No Action,
	CONSTRAINT 'FK_NotaVenta_Emprendedor' FOREIGN KEY ('idEmprendedor') REFERENCES 'Emprendedor' ('idEmprendedor') ON DELETE No Action ON UPDATE No Action
);

CREATE TABLE 'Producto'
(
	'idProducto' INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
	'nombreProducto' TEXT NULL,
	'precio' REAL NULL,
	'stock' NUMERIC NULL,
	'idCategoria' INTEGER NULL,
	CONSTRAINT 'FK_Producto_Categoria' FOREIGN KEY ('idCategoria') REFERENCES 'Categoria' ('idCategoria') ON DELETE No Action ON UPDATE No Action
);
