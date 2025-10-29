create table categorias(
idcate		varchar(10) primary key,
descripcion	varchar(30) not null
);

create table rol(
idrol int auto_increment primary key,
descripcion varchar(100)
);

create table usuario(
idusuario bigint auto_increment primary key,
nombres varchar(100),
apellidos varchar(100),
usuario varchar(50),
clave varchar(50),
idrol int,
constraint fk_usuario_rol foreign key (idrol) references rol(idrol)
);

create table producto(
idproducto		int AUTO_INCREMENT primary key,
codigo varchar(50) not null,
descripcion	varchar(100) ,
precio_compra		decimal(8,2),
stock		int,
idcate		varchar(10) ,
precio_venta	decimal(8,2),
constraint fk_producto_categoria foreign key (idcate) references categorias(idcate)
);

create table cliente(
idclie 			int primary key  auto_increment,
razon_soc		varchar(100),
nombre_ciudad	varchar(100),
direccion_clie	varchar(100),
telefono		varchar(100)
);

create table asesor_vta(
codasesor	int auto_increment primary key,
nombres	varchar(50),
email		varchar(60),
telefono	varchar(15)
);

create table ventas(
nroventa	bigint not null auto_increment,
fecha		datetime,
idclie		int not null,
codasesor	int not null,
subtotal	decimal(8,2),
igv 		decimal(8,2),
total		decimal(8,2),
ganancia decimal(8,2),
constraint fk_venta_cliente  foreign key(idclie) references cliente(idclie),
constraint fk_venta_asesorventa  foreign key(codasesor) references asesor_vta(codasesor),
constraint pk_ventas primary key(nroventa)
);

create table detalle_ventas(
nroventa	bigint not null,
idproducto	int not null,
cantidad_vta	decimal(8,2),
precio_vta	decimal(8,2),
importe_vta		decimal(8,2),
precio_compra decimal(8,2),
constraint fk_detventa_venta foreign key(nroventa) references ventas(nroventa),
constraint fk_detventa_producto  foreign key(idproducto) references producto(idproducto),
constraint pk_detventa primary key(nroventa,idproducto)
);

CREATE VIEW vista_reporte_inventario AS
select p.idproducto AS id_producto,p.codigo AS codigo,
p.descripcion AS nombre_producto,p.stock AS stock,
c.descripcion AS nombre_categoria  from producto p
inner join categorias c on p.idcate = c.idcate;

create view vista_reporte_ventas AS
select v.nroventa as nro_venta, v.fecha as fecha, v.idclie as id_cliente,
c.razon_soc as razon_social, v.codasesor as id_asesor_vta, av.nombres as nombre_asesor_vta,
v.subtotal as subtotal, v.igv as igv, v.total as total
 from ventas v
 inner join cliente c on v.idclie=c.idclie
 inner join asesor_vta av on v.codasesor=av.codasesor;

create view vista_reporte_ganancias AS
 select
 c.idcate as id_categoria,c.descripcion as nombre_categoria,
 sum(dv.importe_vta - (dv.cantidad_vta*dv.precio_compra))  as ganancia
 from
 detalle_ventas dv
 inner join producto p on dv.idproducto=p.idproducto
 inner join categorias c on p.idcate=c.idcate
 inner join ventas v on dv.nroventa=v.nroventa
 group by c.idcate, c.descripcion;
