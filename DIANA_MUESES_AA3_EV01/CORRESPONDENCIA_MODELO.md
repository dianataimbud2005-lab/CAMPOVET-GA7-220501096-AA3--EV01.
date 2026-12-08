# Correspondencia modelo relacional / diagrama de clases / código


| Tabla | Clase (entity) | Relaciones (FK) | Estado en esta evidencia |
|---|---|---|---|
| rol | Rol | — | CRUD /roles |
| usuario | Usuario | id_rol -> rol | CRUD /usuarios + /auth/login |
| producto | Producto | — | CRUD /productos (Módulo Inventario) |
| servicio | Servicio | — | CRUD /servicios (Módulo Inventario) |
| venta | Venta | id_usuario -> usuario | CRUD /ventas (Módulo Ventas) |
| detalle_venta | DetalleVenta | id_venta -> venta; id_producto -> producto; id_servicio -> servicio | se gestiona dentro de /ventas |
| gasto | Gasto | id_usuario -> usuario | CRUD /gastos (Módulo Gastos) |
| factura | Factura | id_venta -> venta (única, 0..1) | entidad + repositorio listos; endpoints pendientes (RF14-16) |
| archivo_factura | ArchivoFactura | id_factura -> factura | entidad + repositorio listos; endpoints pendientes (RF15) |

## Requisitos funcionales cubiertos
| RF | Endpoint |
|---|---|
| RF01 registrar venta | POST /ventas |
| RF02 consultar ventas | GET /ventas, GET /ventas/{id}, GET /ventas?desde=&hasta= |
| RF03 modificar venta | PUT /ventas/{id} |
| RF04 eliminar venta | DELETE /ventas/{id} |
| RF05 registrar gasto | POST /gastos |
| RF06 consultar gastos | GET /gastos |
| RF07 modificar gasto | PUT /gastos/{id} |
| RF08 eliminar gasto | DELETE /gastos/{id} |
| RF09 registrar producto | POST /productos |
| RF10 actualizar producto | PUT /productos/{id} |
| RF11 eliminar producto | DELETE /productos/{id} |
| RF12 consultar inventario | GET /productos |
| RF13 descuento automático de inventario | dentro de POST /ventas (VentaService) |
| RF17 usuarios, roles y login | /usuarios, /roles, POST /auth/login |
| RF14, RF15, RF16 facturas | pendiente (entidades listas) |
| RF18 reportes | pendiente |
