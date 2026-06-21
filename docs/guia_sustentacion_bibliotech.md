# Guia de sustentacion - BiblioTech

## Objetivo del proyecto

BiblioTech es una aplicacion movil Android para administrar una biblioteca. Permite iniciar sesion, gestionar socios y gestionar personal con cuentas de usuario. La informacion se guarda en una base MariaDB llamada `bibliotech`.

## Flujo principal

1. El usuario abre la app en `MainActivity`.
2. Ingresa usuario y contrasena.
3. La contrasena se convierte a SHA-256 con `Seguridad.hashearContr`.
4. `UsuarioDAO.comprobarCredenciales` consulta la tabla `usuario`.
5. Si las credenciales son correctas, se abre `OpcionesActivity`.
6. Desde el menu se puede entrar a socios o personal.

## Gestion de socios

1. `SociosActivity` lista los socios desde `SocioDAO.listarSocios`.
2. `registrar_socio` permite crear un socio nuevo.
3. `EditarSocioActivity` permite buscar, actualizar o eliminar un socio.
4. Los estados del socio vienen de la tabla `estado` con codigo `SOC`.
5. El carnet se genera automaticamente con formato `SOC-00001`.

## Gestion de personal

1. `UsuariosActivity` lista empleados y sus cuentas.
2. `RegistrarUsuActivity` crea un empleado y su usuario.
3. `EditarUsuActivity` actualiza o elimina empleado y usuario.
4. Las operaciones de empleado + usuario se hacen con transaccion para evitar datos incompletos.
5. Los estados usados son:
   - `EMP activo = 17`
   - `USR activo = 19`

## Capas del proyecto

Pantallas Android:
Reciben datos del usuario, validan campos y muestran mensajes.

DTO:
Transportan datos entre la pantalla y el DAO. Ejemplos: `SocioDTO`, `PersonalDTO`, `UsuarioDTO`.

DAO:
Ejecutan consultas SQL con `PreparedStatement`. Ejemplos: `SocioDAO`, `PersonalDAO`, `UsuarioDAO`, `EstadoDAO`.

ConexionBD:
Abre la conexion JDBC hacia MariaDB en `192.168.1.7:3307`, base `bibliotech`.

MariaDB:
Guarda la informacion en tablas como `socio`, `empleado`, `usuario` y `estado`.

## Punto tecnico importante

Las operaciones de red y base de datos se ejecutan en hilos secundarios (`new Thread`). Esto evita bloquear la interfaz de Android y permite que la app siga respondiendo mientras consulta o guarda datos.

## Diagrama

El diagrama visual esta en:

`docs/flujo_proyecto_bibliotech.svg`
