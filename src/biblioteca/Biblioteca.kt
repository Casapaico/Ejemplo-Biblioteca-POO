package biblioteca

// Interfaz para elementos prestables
interface Prestable {
    fun prestar(usuario: String)
    fun devolver()
    fun estaPrestado(): Boolean
}

// Clase abstracta para materiales de biblioteca
abstract class MaterialBiblioteca(val titulo: String, val añoPublicacion: Int) {
    abstract val tipo: String
    abstract fun obtenerInformacion(): String
}

// Clase Libro que hereda de MaterialBiblioteca e implementa Prestable
class Libro(
    titulo: String,
    añoPublicacion: Int,
    val autor: String,
    val isbn: String,
    val genero: String
) : MaterialBiblioteca(titulo, añoPublicacion), Prestable {

    override val tipo: String = "Libro"
    private var prestadoA: String? = null

    override fun obtenerInformacion(): String {
        return """
            Tipo: $tipo
            Título: $titulo
            Autor: $autor
            ISBN: $isbn
            Género: $genero
            Año: $añoPublicacion
            Estado: ${if (estaPrestado()) "Prestado a $prestadoA" else "Disponible"}
        """.trimIndent()
    }

    override fun prestar(usuario: String) {
        if (!estaPrestado()) {
            prestadoA = usuario
            println("'$titulo' ha sido prestado a $usuario")
        } else {
            println("'$titulo' ya está prestado a $prestadoA")
        }
    }

    override fun devolver() {
        if (estaPrestado()) {
            println("'$titulo' ha sido devuelto por $prestadoA")
            prestadoA = null
        } else {
            println("'$titulo' ya estaba disponible")
        }
    }

    override fun estaPrestado(): Boolean = prestadoA != null
}

// Clase Revista que hereda de MaterialBiblioteca
class Revista(
    titulo: String,
    añoPublicacion: Int,
    val numero: Int,
    val editorial: String
) : MaterialBiblioteca(titulo, añoPublicacion) {

    override val tipo: String = "Revista"

    override fun obtenerInformacion(): String {
        return """
            Tipo: $tipo
            Título: $titulo
            Número: $numero
            Editorial: $editorial
            Año: $añoPublicacion
        """.trimIndent()
    }
}

// Clase Biblioteca que gestiona los materiales
class Biblioteca(val nombre: String) {
    private val materiales = mutableListOf<MaterialBiblioteca>()

    fun agregarMaterial(material: MaterialBiblioteca) {
        materiales.add(material)
        println("✅ Material agregado: ${material.titulo}")
    }

    fun listarMateriales() {
        println("\n=== MATERIALES EN $nombre ===")
        materiales.forEachIndexed { index, material ->
            println("${index + 1}. ${material.obtenerInformacion()}")
            println("─".repeat(50))
        }
    }

    fun buscarPorTitulo(titulo: String): List<MaterialBiblioteca> {
        return materiales.filter { it.titulo.contains(titulo, ignoreCase = true) }
    }

    fun buscarPorTipo(tipo: String): List<MaterialBiblioteca> {
        return materiales.filter { it.tipo == tipo }
    }
}

fun main() {
    // Crear instancia de biblioteca
    val biblioteca = Biblioteca("Biblioteca Central")

    // Crear algunos materiales
    val libro1 = Libro(
        "Cien años de soledad",
        1967,
        "Gabriel García Márquez",
        "978-8437604947",
        "Realismo mágico"
    )

    val libro2 = Libro(
        "1984",
        1949,
        "George Orwell",
        "978-0451524935",
        "Distopía"
    )

    val revista1 = Revista(
        "National Geographic",
        2024,
        150,
        "National Geographic Society"
    )

    // Agregar materiales a la biblioteca
    biblioteca.agregarMaterial(libro1)
    biblioteca.agregarMaterial(libro2)
    biblioteca.agregarMaterial(revista1)

    // Probar funcionalidad de préstamo
    println("\n=== SISTEMA DE PRÉSTAMOS ===")
    libro1.prestar("Juan Pérez")
    libro1.prestar("María García") // Debe mostrar que ya está prestado
    libro1.devolver()
    libro1.prestar("María García") // Ahora sí puede prestarse

    // Listar todos los materiales
    biblioteca.listarMateriales()

    // Búsquedas
    println("\n=== BÚSQUEDAS ===")
    val resultados = biblioteca.buscarPorTitulo("1984")
    println("Resultados de búsqueda:")
    resultados.forEach { println("- ${it.titulo} (${it.tipo})") }

    val libros = biblioteca.buscarPorTipo("Libro")
    println("\nTotal de libros: ${libros.size}")
}