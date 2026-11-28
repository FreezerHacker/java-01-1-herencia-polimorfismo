# Exercici 1 – Instruments musicals

En este ejercicio he hecho una clase abstracta Instrument con nombre y precio y un método play() sin cuerpo. Luego tres clases hijas (viento, cuerda y percusión) que heredan de Instrument con extends y cada una tiene su propio play() que saca un mensaje distinto.

En el Main creo un instrumento de cada tipo. Las variables son todas de tipo Instrument, pero cuando llamo a play() cada uno suena diferente. Eso es el polimorfismo.

## Bloques static

He puesto un bloque static en cada clase hija para ver cuándo se cargan. Lo que he visto es que la clase se carga solo una vez, la primera vez que se usa.

Lo he probado de dos formas:
Creando un objeto con new. La primera vez sale el mensaje de "cargada", pero si creo otro tambor ya no vuelve a salir.Llamando a un método static (StringInstrument.info() sin crear ningún objeto. La clase se carga igual y el mensaje sale antes que el del método.

## Bloque de inicialización

Es como el bloque static pero sin poner static. La diferencia es que este se ejecuta cada vez que creas un objeto. Yo he creado dos tambores y me ha salido el mensaje dos veces, mientras que el de static solo salió una.

O sea, el static va con la clase y se ejecuta una vez, y el de inicialización va con cada objeto y se ejecuta en cada new.