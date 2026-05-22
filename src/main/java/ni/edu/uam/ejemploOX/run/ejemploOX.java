package ni.edu.uam.ejemploOX.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 */

public class ejemploOX {

	public static void main(String[] args) throws Exception {
		DBServer.start("ejemploOX-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("ejemploOX"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
