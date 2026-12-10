1. No heu tocat EquipController , i ara els equips són a MySQL. Per què ha estat possible?

Es posible porque ahora lainformación se guarda en un repositorio

2. Llevau el @Transactional de modifica , compilau i enviau un PUT . Què torna l'API, i què hi ha a la
   taula? Per què? Després, tornau-lo a posar.

Devuelve un status 200 con el equipo modificado

3. Enviau un POST amb el cos {} . A material-crud era un 201 . Què torna ara, qui l'ha aturat, i què
   hauria de tornar?

Si envío un {}, me devuelve un status 500 ya que no se permite enviar valores null.
El error que debería devolver es un 400 ya que el error se debe a que la información que se envía es incorrecta