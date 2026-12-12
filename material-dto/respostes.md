**1. El POST de peticions.http du "id": 1 , "disponible": false i "dataAlta": "2020-01-
01" . Què se'n fa, d'aquests valors? I per què crea ja no necessita setId(null) ?**

Esos valores obtiene valores por defecto, el id se asigna solo, disponible se pone como true y la fecha pone la fecha actual en la que se ha creado.
Crea no necesita setId(null) porque ya se asigna un id de forma automática

**2. preu és a EquipPeticio , però no a EquipDto . Té sentit? Com comprovaríeu que es guarda?**

Si tiene sentido ya que la entrada y la salida no han de tener la misma información.
Para comprobar si se guarda, podemos consultar la base de datos

**3. A material-mysql , el JSON duia l' id de MySQL, i ara no. Un client el troba a faltar? A 4-dto , en
   canvi, TascaDto sí que du l' id . Per què?**

No, el id no es necesario ya que para buscar equipos, se puede buscar usando su código.
En el dto si que es necesario porque permite al usuario saber que tarea concreta está viendo