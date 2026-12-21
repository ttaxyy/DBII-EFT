# Backend Pet Salud

Backend para el proyecto de Examen Final Transversal. Ejercicios de seguridad, pruebas unitarias con JUnit, y
documentación con OpenAPI y HATEOAS.

## Endpoints importantes

| Método | Ruta                                 | Descripción                                          |
|--------|--------------------------------------|------------------------------------------------------|
| POST   | /api/auth/login                      | Inicia sesión                                        |
| POST   | /api/usuarios/registro               | Registra un nuevo usuario                            |
| POST   | /api/citas                           | Agrega una cita nueva                                |
| GET    | /api/citas                           | Lista todas las citas                                |
| GET    | /api/citas/{id}                      | Obtiene una cita específica                          |
| POST   | /api/mascotas/propietario/{propietarioId}| Registra una nueva mascota                       |
| GET    | /api/mascotas/{id}/                  | Obtiene una mascota específica                       |
