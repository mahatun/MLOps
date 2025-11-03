import java.io._

object DemoWrite {
  // Scala 2.11 : def main(args: Array[String]) { ... }
  // Scala 3    : def main(args: Array[String]) = { ... }
  def main(args: Array[String]) = {
    val writer = new PrintWriter(new File("test.txt"))
    try {
      writer.write("Hello Scala")
    } finally {
      writer.close()
    }
    println("Fichier 'test.txt' écrit dans le dossier courant.")
  }
}
