package model.words;

import java.util.Random;

/**
 * Class implementing IWords for managing word generation, selection and verification.
 */
public class Words implements IWords{
	private final Random random = new Random();
	
	private final String[][] levels = {
            {"hola mundo", "java básico", "modo historia", "sol"},
            {"programación estructurada", "clase abstracta", "bucle infinito", "luz"},
            {"estructura de datos", "memoria dinámica", "variable global", "mar"},
            {"sistema operativo", "compilador moderno", "herencia simple", "red"},
            {"vida", "código", "java", "loop"},
            {"interfaz gráfica", "evento del botón", "tiempo límite", "nube"},
            {"máquina virtual", "compilar proyecto", "entrada estándar", "git"},
            {"programación orientada a objetos", "nivel avanzado", "control de flujo", "cpu"},
            {"desarrollo backend", "diseño modular", "arquitectura limpia", "ram"},
            {"debug", "array", "null", "byte"},
            {"clase final", "método estático", "atributo privado", "redes"},
            {"algoritmo eficiente", "estructura jerárquica", "modelo entidad relación", "datos"},
            {"lógica booleana", "expresión lambda", "colección dinámica", "linux"},
            {"compresión de datos", "inteligencia artificial", "máquina de estados", "proxy"},
            {"if", "for", "while", "switch"},
            {"patrón de diseño", "arquitectura cliente servidor", "base de datos relacional", "cloud"},
            {"memoria heap", "programa concurrente", "hilo secundario", "hash"},
            {"proceso en ejecución", "entrada del usuario", "salida estándar", "json"},
            {"estructura repetitiva", "condición verdadera", "bloque try catch", "html"},
            {"web", "api", "sql", "xml"},
            {"motor gráfico", "simulación virtual", "renderizado rápido", "pixel"},
            {"modelo tridimensional", "animación fluida", "colisión simple", "frame"},
            {"optimización avanzada", "respuesta inmediata", "interacción usuario", "cache"},
            {"sistema distribuido", "sincronización precisa", "memoria compartida", "nodo"},
            {"bit", "log", "key", "map"},
            {"desarrollo móvil", "aplicación híbrida", "control de versiones", "repo"},
            {"arquitectura limpia", "inyección de dependencias", "principio sólido", "class"},
            {"ciclo de vida", "interfaz funcional", "estructura modular", "thread"},
            {"procesamiento paralelo", "computación en la nube", "modelo reactivo", "stack"},
            {"int", "var", "let", "run"},
            {"entorno virtual", "programación funcional", "gestión de memoria", "queue"},
            {"patrón observador", "modelo vista controlador", "expresión regular", "event"},
            {"estructura abstracta", "optimización dinámica", "proceso asíncrono", "token"},
            {"compilación cruzada", "arquitectura escalable", "seguridad básica", "port"},
            {"git", "bug", "jar", "sdk"},
            {"java", "node", "rust", "dart"},
            {"loop", "byte", "void", "enum"},
            {"hash", "heap", "json", "yaml"},
            {"code", "task", "sync", "core"},
            {"data", "flow", "test", "mock"},
            {"run", "build", "push", "pull"},
            {"fast", "slow", "hard", "soft"},
            {"true", "false", "null", "init"},
            {"play", "game", "win", "fail"},
            {"end", "max", "min", "try"}
    };

	/**
	 * Generates and return a random word for the game
	 * @param level integer provided to get a random ord
	 * @return a random word as a string.
	 */
    @Override
    public String getWord(int level){
		return levels[level][random.nextInt(levels[level].length)];
	}
	
	@Override
	public int totalLevels(){
		return levels.length;
	}
}
