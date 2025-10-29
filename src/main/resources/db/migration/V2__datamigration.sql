insert into categorias (idcate,descripcion)
values ('C01','Lapiceros');
insert into categorias (idcate,descripcion)
values ('C02','Cuadernos');

insert into producto
(codigo, descripcion,precio_compra,precio_venta,stock,idcate)values
('P000001','Lapicero Pelicano',1.20,1.50,100,'C01'),
('P000002','Lapicero Faber',0.80,1,100,'C01'),
('P000003','Lapicero Pilot',1.80,2.20,100,'C01'),
('P000004','Cuaderno Alpha',4.50,5.00,100,'C02'),
('P000005','Cuaderno Shark',2.50,3.00,100,'C02'),
('P000006','Cuaderno Stanford',4.50,5.00,100,'C02');

insert into rol (descripcion) values ('Administrador'),('Usuario');

insert into usuario (nombres,apellidos,usuario,clave,idrol)
values('edu','chavez','admin','123',1);

insert into cliente (idclie,razon_soc,nombre_ciudad,direccion_clie,telefono)
values
(1,'Libreria Pepito','Lima','av.los heroes 1220','123-4550'),
(2,'Libreria Rosa','Lima','av.los heroes 1221','123-4551'),
(3,'Libreria America','Tacna','av.los heroes 1222','123-4552'),
(4,'Libreria San Juan','Arequipa','av.los heroes 1223','123-45653'),
(5,'Libreria Santo Domingo','Lima','av.los heroes 1224','123-4554'),
(6,'Libreria San Jose','Lima','av.los heroes 1225','123-4555'),
(7,'Libreria Santa Monica','Lima','av.los heroes 1226','123-4556'),
(8,'Libreria Felipe','Piura','av.los heroes 1227','123-4557'),
(9,'Libreria Timoteo','Lima','av.los heroes 1228','123-4558'),
(10,'Libreria Francisco','Ayacucho','av.los heroes 1229','123-4559');

insert into asesor_vta (nombres,email,telefono)
values
('Abraham Hinojosa','ahinojosa@empresa.com','919521000'),
('Daniel Rosales','drosalesa@empresa.com','919521001');
