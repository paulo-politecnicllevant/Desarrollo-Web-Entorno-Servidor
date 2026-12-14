**1. Un codi mal escrit és un 400 , i esborrar un equip prestat, un 409 . Per què cap anotació no pot
   comprovar el segon? I per què no és també un 400 ?**

Porque las anotaciones solo comprueban los valores de la petición.
No es un 400 porque la petición está bien realizada

**2. Per què el codi du @NotNull i @Pattern , i no @NotBlank ? Què rebria el client amb un codi "" si
   en dugués tots tres?**

El codi no lleva @NotBlank porque se busca comprobar que el código tenga una estructura concreta.
Si codi tuviera las 3 anotaciones, se producirían errores ya que habría un conflicto entre los mensajes que le llegarían al cliente

**3. El PUT no canvia el codi, que és el de la URL. Però ara, si el cos no en du, és un 400 . Té sentit? Què
   hi podríeu fer?**

No tiene sentido ya que se estarñia obligando al cliente a enviar información que se ignora. Para solucionar
esto, se podría crear un DTO para el método de PUT