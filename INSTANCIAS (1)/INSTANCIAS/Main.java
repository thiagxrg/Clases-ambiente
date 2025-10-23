public class Main {
public static void main(String[] args) {
    //Mesa
        Mesa mesa01 = new Mesa("Cafe",3.5,"Madera","4 personas");
        Mesa mesa02 = new Mesa("Negra",2.5,"Metal","2 personas");
        Mesa mesa03 = new Mesa("Blanca",4.0,"Plastico","6 personas");
        Mesa mesa04 = new Mesa("Roja",3.0,"Vidrio","4 personas");
        Mesa mesa05 = new Mesa("Verde",2.0,"Madera","2 personas");
        mesa01.mostrarInfo();
        mesa02.mostrarInfo();
        mesa03.mostrarInfo();
        mesa04.mostrarInfo();
        mesa05.mostrarInfo();

        //Silla
        Silla silla01 = new Silla("Oficina","Cuero",1.2,"Negra");
        Silla silla02 = new Silla("Comedor","Madera",1.0,"Cafe");
        Silla silla03 = new Silla("Jardin","Plastico",0.8,"Verde");
        Silla silla04 = new Silla("Gaming","Metal",1.5,"Roja");
        Silla silla05 = new Silla("Plegable","Aluminio",0.7,"Azul");
        silla01.mostrarInfo();
        silla01.Desplazarse();
        silla02.mostrarInfo();
        silla02.Desplazarse();
        silla03.mostrarInfo();
        silla03.Desplazarse();
        silla04.mostrarInfo();
        silla04.Desplazarse();
        silla05.mostrarInfo();
        silla05.Desplazarse();

        //Tablero
        Tablero tablero01 = new Tablero("Madera","Cafe",1.5,"Moderno");
        Tablero tablero02 = new Tablero("Metal","Negra",1.2,"Moderno");
        Tablero tablero03 = new Tablero("Plastico","Blanca",1.0,"Moderno");
        Tablero tablero04 = new Tablero("Vidrio","Transparente",1.8,"Moderno");
        Tablero tablero05 = new Tablero("Aluminio","Gris",1.3,"Portatil");
        tablero01.mostrarInfo();
        tablero02.mostrarInfo();
        tablero03.mostrarInfo();
        tablero04.mostrarInfo();
        tablero05.mostrarInfo();

        //Televisor
        Televisor tele01 = new Televisor("X123","55 pulgadas","Samsung","Plastico");
        Televisor tele02 = new Televisor("Y456","65 pulgadas","LG","Metal");
        Televisor tele03 = new Televisor("Z789","75 pulgadas","Sony","Vidrio");
        Televisor tele04 = new Televisor("A321","50 pulgadas","LG","Aluminio");
        Televisor tele05 = new Televisor("B654","60 pulgadas","Toshiba","Plastico");
        tele01.mostrarInfo();
        tele01.Encender();
        tele01.Apagar();
        tele02.mostrarInfo();
        tele02.Encender();
        tele02.Apagar();
        tele03.mostrarInfo();
        tele03.Encender();
        tele03.Apagar();
        tele04.mostrarInfo();
        tele04.Encender();
        tele04.Apagar();
        tele05.mostrarInfo();
        tele05.Encender();

        //Computador
        Computador compu01 = new Computador("Inspiron","Dell","Portatil","15 pulgadas","Negro");
        Computador compu02 = new Computador("MacBook Pro","Apple","Portatil","16 pulgadas","Gris");
        Computador compu03 = new Computador("Victus","Lenovo","Portatil","14 pulgadas","Negro");
        Computador compu04 = new Computador("Pavilion","HP","Portatil","15 pulgadas","Plateado");
        Computador compu05 = new Computador("Tuf","Asus","Portatil","17 pulgadas","Rojo");
        compu01.mostrarInfo();
        compu01.Encender();
        compu01.Apagar();
        compu02.mostrarInfo();
        compu02.Encender();
        compu02.Apagar();
        compu03.mostrarInfo();
        compu03.Encender();
        compu03.Apagar();
        compu04.mostrarInfo();
        compu04.Encender();
        compu04.Apagar();
        compu05.mostrarInfo();
        compu05.Encender();
        compu05.Apagar();
        
        //Aire acondicionado
        Aireacondicionado aire01 = new Aireacondicionado ("CoolMaster","Grande","Blanco","Plastico");
        Aireacondicionado aire02 = new Aireacondicionado ("FrostBite","Mediano","Gris","Plastico");
        Aireacondicionado aire03 = new Aireacondicionado ("BreezeX","Pequeño","Negro","Plastico");
        Aireacondicionado aire04 = new Aireacondicionado ("ChillPro","Grande","Azul","Plastico");
        Aireacondicionado aire05 = new Aireacondicionado ("AirWave","Mediano","Blanco","Plastico");
        aire01.mostrarInfo();
        aire01.CambiarTemperatura();
        aire02.mostrarInfo();
        aire02.CambiarTemperatura();
        aire03.mostrarInfo();
        aire03.CambiarTemperatura();
        aire04.mostrarInfo();
        aire04.CambiarTemperatura();
        aire05.mostrarInfo();
        aire05.CambiarTemperatura();

        //Locker 
        Locker locker01 = new Locker("SecureBox","Mediano","50L","Metal");
        Locker locker02 = new Locker("SafeKeep","Grande","100L","Metal");
        Locker locker03 = new Locker("StoreIt","Pequeño","30L","Plastico");
        Locker locker04 = new Locker("LockAway","Mediano","60L","Metal");
        Locker locker05 = new Locker("GuardAll","Grande","120L","Metal");
        locker01.mostrarInfo();
        locker01.Abrir();
        locker01.Cerrar();
        locker02.mostrarInfo();
        locker02.Abrir();
        locker02.Cerrar();
        locker03.mostrarInfo();
        locker03.Abrir();
        locker03.Cerrar();
        locker04.mostrarInfo();
        locker04.Abrir();
        locker04.Cerrar();
        locker05.mostrarInfo();
        locker05.Abrir();
        locker05.Cerrar();

        //Ventana
        Ventana ventana01 = new Ventana("Grande","V123","Corrediza","Blanca");
        Ventana ventana02 = new Ventana("Mediana","V456","Abatible","Marron");
        Ventana ventana03 = new Ventana("Pequeña","V789","Fija","Negra");
        Ventana ventana04 = new Ventana("Grande","V321","Corrediza","Gris");
        Ventana ventana05 = new Ventana("Mediana","V654","Abatible","Azul");
        ventana01.mostrarInfo();
        ventana01.Abrir();
        ventana01.Cerrar();
        ventana02.mostrarInfo();
        ventana02.Abrir();
        ventana02.Cerrar();
        ventana03.mostrarInfo();
        ventana03.Abrir();
        ventana03.Cerrar();
        ventana04.mostrarInfo();
        ventana04.Abrir();
        ventana04.Cerrar();
        ventana05.mostrarInfo();
        ventana05.Abrir();
        ventana05.Cerrar();

        //Lampara
        Lampara lampara01 = new Lampara("Blanca","Mediana","Alta","Moderna");
        Lampara lampara02 = new Lampara("Negra","Pequeña","Media","Clasica");
        Lampara lampara03 = new Lampara("Roja","Grande","Baja","Vintage");
        Lampara lampara04 = new Lampara("Azul","Mediana","Alta","Moderna");
        Lampara lampara05 = new Lampara("Verde","Pequeña","Media","Clasica");
        lampara01.mostrarInfo();
        lampara01.Encender();
        lampara01.Apagar();
        lampara02.mostrarInfo();
        lampara02.Encender();
        lampara02.Apagar();
        lampara03.mostrarInfo();
        lampara03.Encender();
        lampara03.Apagar();
        lampara04.mostrarInfo();
        lampara04.Encender();
        lampara04.Apagar();
        lampara05.mostrarInfo();
        lampara05.Encender();
        lampara05.Apagar();

        //Impresora
        Impresora impresora01 = new Impresora("HP LaserJet","Negra","Laser","grande");
        Impresora impresora02 = new Impresora("Canon Pixma","Blanca","de tinta","grande");
        Impresora impresora03 = new Impresora("Epson EcoTank","Gris","de tinta","grande");
        Impresora impresora04 = new Impresora("Brother HL-L2350DW","Negra","Laser","pequeña");
        Impresora impresora05 = new Impresora("Samsung Xpress","Blanca","Laser","pequeña");

        impresora01.mostrarInfo();
        impresora01.Imprimir();
        impresora01.Escanear();
        impresora02.mostrarInfo();
        impresora02.Imprimir();
        impresora02.Escanear();
        impresora03.mostrarInfo();
        impresora03.Imprimir();
        impresora03.Escanear();
        impresora04.mostrarInfo();
        impresora04.Imprimir();
        impresora04.Escanear();
        impresora05.mostrarInfo();
        impresora05.Imprimir();
        impresora05.Escanear();

        //Pared
        Pared pared01 = new Pared("Blanca","Liso","3 metros","Yeso");
        Pared pared02 = new Pared("Azul","Texturizado","4 metros","Concreto");
        Pared pared03 = new Pared("Verde","Liso","2.5 metros","Madera");
        Pared pared04 = new Pared("Amarilla","Texturizado","3.5 metros","Ladrillo");
        Pared pared05 = new Pared("Gris","Liso","4.5 metros","Yeso");
        pared01.mostrarInfo();
        pared02.mostrarInfo();
        pared03.mostrarInfo();
        pared04.mostrarInfo();
        pared05.mostrarInfo();

        //Techo
        Techo techo01 = new Techo("Blanco","Liso","teja","Plano");
        Techo techo02 = new Techo("Gris","Texturizado","Concreto","Inclinada");
        Techo techo03 = new Techo("Beige","Liso","Madera","Abovedada");
        Techo techo04 = new Techo("Azul","Texturizado","Ladrillo","Plano");
        Techo techo05 = new Techo("Marron","Liso","teja","Inclinada");
        techo01.mostrarInfo();  
        techo02.mostrarInfo();
        techo03.mostrarInfo();
        techo04.mostrarInfo();
        techo05.mostrarInfo();

        //Suelo
        Suelo suelo01 = new Suelo("Madera","Cafe","baldosas","Laminado");
        Suelo suelo02 = new Suelo("Ceramica","Blanco","cemento","Antideslizante");
        Suelo suelo03 = new Suelo("Vinilo","Gris","baldosas","Resistente");
        Suelo suelo04 = new Suelo("Alfombra","Rojo","baldosas","Suave");
        Suelo suelo05 = new Suelo("Cemento","Gris","baldosas","Pulido");
        suelo01.mostrarInfo();
        suelo02.mostrarInfo();
        suelo03.mostrarInfo();
        suelo04.mostrarInfo();
        suelo05.mostrarInfo();

        //Conector
        Conector conector01 = new Conector("2","para cargador de celular","Bueno","Debajo de la mesa");
        Conector conector02 = new Conector("3","para computador","Regular","Detras del computador");
        Conector conector03 = new Conector("1","para televisor","Malo","Detras del televisor");
        Conector conector04 = new Conector("4","para impresora","Bueno","Debajo de la impresora");
        Conector conector05 = new Conector("2","para aire acondicionado","Regular","Detras del aire acondicionado");
        conector01.mostrarInfo();
        conector01.SuministrarEnergia();
        conector02.mostrarInfo();
        conector02.SuministrarEnergia();
        conector03.mostrarInfo();
        conector03.SuministrarEnergia();
        conector04.mostrarInfo();
        conector04.SuministrarEnergia();
        conector05.mostrarInfo();
        conector05.SuministrarEnergia();

        //Marcador
        Marcador marcador01 = new Marcador("Negro","Grueso","15 cm","Borrable");
        Marcador marcador02 = new Marcador("Rojo","Fino","10cm","Permanente");
        Marcador marcador03 = new Marcador("Azul","Mediano","12cm","Borrable");
        Marcador marcador04 = new Marcador("Verde","Grueso","10cm","Permanente");
        Marcador marcador05 = new Marcador("Morado","Fino","8cm","Borrable");

        marcador01.mostrarInfo();
        marcador01.Escribir();
        marcador02.mostrarInfo();
        marcador02.Escribir();
        marcador03.mostrarInfo();
        marcador03.Escribir();
        marcador04.mostrarInfo();
        marcador04.Escribir();
        marcador05.mostrarInfo();
        marcador05.Escribir();

        //Borrador
        Borrador borrador01 = new Borrador("Blanco","Pequeño","Goma de borrar","Borratop");
        Borrador borrador02 = new Borrador("Negro","Mediano","Goma de borrar","cahtn");
        Borrador borrador03 = new Borrador("Azul","Grande","Goma de borrar","norma");
        Borrador borrador04 = new Borrador("Rojo","Pequeño","Goma de borrar","fabercastle");
        Borrador borrador05 = new Borrador("Verde","Mediano","Goma de borrar","pinturillo");

        borrador01.mostrarInfo();
        borrador01.Borrar();
        borrador02.mostrarInfo();
        borrador02.Borrar();
        borrador03.mostrarInfo();
        borrador03.Borrar();
        borrador04.mostrarInfo();
        borrador04.Borrar();
        borrador05.mostrarInfo();
        borrador05.Borrar();

        //Escritorio
        Escritorio escritorio01 = new Escritorio("Moderno","Esquinero","3 cajones","1.5 metros");
        Escritorio escritorio02 = new Escritorio("Clasico","Rectangular","2 cajones","1.2 metros");
        Escritorio escritorio03 = new Escritorio("Minimalista","Flotante","1 cajon","1 metro");
        Escritorio escritorio04 = new Escritorio("Industrial","Metalico","4 cajones","1.8 metros");
        Escritorio escritorio05 = new Escritorio("Vintage","De madera","3 cajones","1.4 metros");
        escritorio01.mostrarInfo();
        escritorio02.mostrarInfo();
        escritorio03.mostrarInfo();
        escritorio04.mostrarInfo();
        escritorio05.mostrarInfo();

        //Puerta
        Puerta puerta01 = new Puerta("transparente0" , "1.5 metros" , "corrediza" , "Moderna");
        Puerta puerta02 = new Puerta("marron" , "2 metros" , "abatible" , "Clasica");
        Puerta puerta03 = new Puerta("blanca" , "1.8 metros" , "corrediza" , "Moderna");
        Puerta puerta04 = new Puerta("negra" , "2.2 metros" , "abatible" , "Clasica");
        Puerta puerta05 = new Puerta("gris" , "1.6 metros" , "corrediza" , "Moderna");
        puerta01.mostrarInfo();
        puerta01.Abrir();
        puerta01.Cerrar();
        puerta02.mostrarInfo();
        puerta02.Abrir();
        puerta02.Cerrar();
        puerta03.mostrarInfo();
        puerta03.Abrir();
        puerta03.Cerrar();
        puerta04.mostrarInfo();
        puerta04.Abrir();
        puerta04.Cerrar();
        puerta05.mostrarInfo();
        puerta05.Abrir();
        puerta05.Cerrar();

        //Interruptor
        Interruptor interruptor01 = new Interruptor("Blanco","Pequeño","Plastico","Moderno");
        Interruptor interruptor02 = new Interruptor("Negro","Mediano","Metal","Clasico");
        Interruptor interruptor03 = new Interruptor("Gris","Grande","Plastico","Moderno");
        Interruptor interruptor04 = new Interruptor("Azul","Pequeño","Metal","Clasico");
        Interruptor interruptor05 = new Interruptor("Rojo","Mediano","Plastico","Moderno");
        interruptor01.mostrarInfo();
        interruptor01.Encender();
        interruptor01.Apagar();
        interruptor02.mostrarInfo();
        interruptor02.Encender();
        interruptor02.Apagar();
        interruptor03.mostrarInfo();
        interruptor03.Encender();
        interruptor03.Apagar();
        interruptor04.mostrarInfo();
        interruptor04.Encender();
        interruptor04.Apagar();
        interruptor05.mostrarInfo();
        interruptor05.Encender();
        interruptor05.Apagar();

        //Cuadro
        Cuadro cuadro01 = new Cuadro("Cafe","Moderno","50x70 cm");
        Cuadro cuadro02 = new Cuadro("Negro","Clasico","60x80 cm");
        Cuadro cuadro03 = new Cuadro("Blanco","Abstracto","40x60 cm");
        Cuadro cuadro04 = new Cuadro("Gris","Moderno","70x90 cm");
        Cuadro cuadro05 = new Cuadro("Azul","Clasico","80x100 cm");
        cuadro01.mostrarInfo();
        cuadro02.mostrarInfo();
        cuadro03.mostrarInfo();
        cuadro04.mostrarInfo();
        cuadro05.mostrarInfo();

        //Mouse
        Mouse mouse01 = new Mouse("15cm","Alámbrico","Logitech","Negro");
        Mouse mouse02 = new Mouse("12cm","Inalámbrico","Microsoft","Blanco");
        Mouse mouse03 = new Mouse("14cm","Alámbrico","Razer","Verde");
        Mouse mouse04 = new Mouse("13cm","Inalámbrico","Apple","Gris");
        Mouse mouse05 = new Mouse("16cm","Alámbrico","HP","Azul");
        mouse01.mostrarInfo();
        mouse01.EnviarseñalAlComputador();
        mouse02.mostrarInfo();
        mouse02.EnviarseñalAlComputador();
        mouse03.mostrarInfo();
        mouse03.EnviarseñalAlComputador();
        mouse04.mostrarInfo();
        mouse04.EnviarseñalAlComputador();
        mouse05.mostrarInfo();
        mouse05.EnviarseñalAlComputador();

        //Teclado
        Teclado teclado01 = new Teclado("Negro","20 cm","mecanico","logitech");
        Teclado teclado02 = new Teclado("Blanco","18 cm","membrana","apple");
        Teclado teclado03 = new Teclado("Gris","22 cm","mecanico","razer");    
        Teclado  teclado04 = new Teclado("Azul","19 cm","membrana","hp");
        Teclado teclado05 = new Teclado("Rojo","21 cm","mecanico","dell");

        teclado01.mostrarInfo();
        teclado01.ConvertirlasPulsacionesEnTexto();
        teclado02.mostrarInfo();
        teclado02.ConvertirlasPulsacionesEnTexto();
        teclado03.mostrarInfo();
        teclado03.ConvertirlasPulsacionesEnTexto();
        teclado04.mostrarInfo();
        teclado04.ConvertirlasPulsacionesEnTexto();
        teclado05.mostrarInfo();
        teclado05.ConvertirlasPulsacionesEnTexto();

        //Cargador
        Cargador cargador01 = new Cargador("HP","15 cm","negro","USB-C");
        Cargador cargador02 = new Cargador("Apple","20 cm","blanco","Lightning");
        Cargador cargador03 = new Cargador("Samsung","10 cm","gris","USB-C");
        Cargador cargador04 = new Cargador("Dell","25 cm","negro","USB-A");
        Cargador cargador05 = new Cargador("Lenovo","30 cm","blanco","USB-C");
        cargador01.mostrarInfo();
        cargador01.ConvertirEnergia();
        cargador02.mostrarInfo();
        cargador02.ConvertirEnergia();
        cargador03.mostrarInfo();
        cargador03.ConvertirEnergia();
        cargador04.mostrarInfo();
        cargador04.ConvertirEnergia();
        cargador05.mostrarInfo();
        cargador05.ConvertirEnergia();

        //PaletaSeñalizadora
        PaletaSeñalizadora paleta01 = new PaletaSeñalizadora("Rojo","Ambiente 209-1","30cm");
        PaletaSeñalizadora paleta02 = new PaletaSeñalizadora("Verde","Ambiente 209-2","30cm");
        PaletaSeñalizadora paleta03 = new PaletaSeñalizadora("Azul","Ambiente 209-3","30cm");
        PaletaSeñalizadora paleta04 = new PaletaSeñalizadora("Amarillo","Ambiente 209-4","30cm");
        PaletaSeñalizadora paleta05 = new PaletaSeñalizadora("Naranja","Ambiente 209-5","30cm");
        paleta01.mostrarInfo();
        paleta02.mostrarInfo();
        paleta03.mostrarInfo();
        paleta04.mostrarInfo();
        paleta05.mostrarInfo();
}
    }
