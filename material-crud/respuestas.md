**1. A les tasques de 2-crud , un POST no pot donar mai un 409 . Al material, sí. Per què?**

Sucede así porque, porque en el primer caso, el id es un autoincrement, por lo que es imposible que se duplique

**2. Enviau un POST amb el cos {} . Què torna, i què hi ha ara a la llista d'equips? Què hauria de passar?**

Si envío el post, me saldrá un 201, se creará un equipo vacío. 
En la lista se pueden ver todos los equipos, incluido el equipo vacío.
Lo que debería pasar es que saltase un error ya que se realiza una petición inválida

**3. Qui decideix que un codi repetit no es pot crear, i qui decideix que és un 409 ? Per què no ho fa tot la mateixa
classe?**

La clase GestorMaterial es quien decide que un código repetido no se puede crear y EquipController es quien decide si es un 409.
No lo hace todo la misma clase para no mezclar capas y separar las responsabilidades