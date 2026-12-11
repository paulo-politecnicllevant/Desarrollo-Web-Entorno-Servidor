**1. ?tipus=impressora dona un 200 amb [] , i /api/equips/PROJ-99 , un 404 . Per què no un 404 tots dos?**

?tipus impresora da un 200 ya que la petición está bien formulada, el resultado es una array vacía ya que no hay ningún tipo que sea impresora, mientras que en el otro caso, el error se debe a que estás buscando un equipo concreto que no existe

**2. Llevau @Service de GestorMaterial , i engegau. Què diu el log, i per què? Tornau-lo a posar.**

Error del log: 
    Error starting ApplicationContext. To display the condition evaluation report re-run your application with 'debug' enabled.
    2026-12-02T09:55:37.630+01:00 ERROR 30006 --- [ejercicio-material-inicio] [  restartedMain] o.s.b.d.LoggingFailureAnalysisReporter   : 
    
    ***************************
    APPLICATION FAILED TO START
    ***************************
    
    Description:
    
    Field gestorMaterial in org.example.ejerciciomaterialinicio.controller.EquipController required a bean of type 'org.example.ejerciciomaterialinicio.model.GestorMaterial' that could not be found.
    
    The injection point has the following annotations:
        - @org.springframework.beans.factory.annotation.Autowired(required=true)

El error se debe a que si quito el Service, me quedo sin un Bean para que Spring inyecte