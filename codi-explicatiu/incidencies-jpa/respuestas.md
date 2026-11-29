Incidències de l'aula, amb JPA - Respuestas
DWES · 2º DAW · Tema 2

**1. Comparau IncidenciaDaoJpa amb TallerDaoJdbcImpl de 6-jpa , que fa la mateixa feina amb
JDBC. Què ha desaparegut? Qui ho fa ara?**

Lo que ha desaparecido es  el SQL escrito a mano, y los try-catch con la conexión, ahora lo hace Hibernate
a partir de las anotaciones de la entidad

**2. A resol , on és l' UPDATE ? Mirau-lo al log: quines columnes actualitza? Si l'haguéssiu escrit a mà amb
JDBC, quines hauria de tocar?**

En resol no hay ningún UPDATE.
En el log se ve que se actualizan todas las columnas de la entidad.
Si lo hubiera escrito a mano, habría tenido que tocar la columna resolta

**3. Llevau @Table , compilau i recarregau. Què diu l'error, i per què? Després, tornau-la a posar.**

Si quito @Table, el error dice que no existe la tabla, esto es porque es case sensitive

**4. Imaginau que resol crida setResolta(true) després de callInTransaction , amb l'objecte  que ha tornat.
Es guardaria? Per què?**

No, no se guardaría porque cuando callInTransaction termina, la transacción ya se ha hecho y el EntityManager 
se ha cerrado 