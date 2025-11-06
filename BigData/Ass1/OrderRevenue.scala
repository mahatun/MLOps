import scala.io.Source

object OrderRevenue {
  def main(args: Array[String]): Unit = {
    // Vérifier que l'argument a été passé
    if (args.length == 0) {
      println("Erreur : Vous devez passer un ID de commande en argument")
      println("Utilisation : OrderRevenue <id_commande>")
      System.exit(1)
    }
    
    // Récupérer l'ID de la commande depuis les arguments
    val orderId = args(0).toInt
    
    // Lire le fichier
    val orderItems = Source.fromFile("part-00000").getLines
    
    // Filter, Map, Reduce pour calculer le revenu
    val orderRevenue = orderItems
      .filter(oi => oi.split(",")(1).toInt == orderId)
      .map(oi => oi.split(",")(4).toFloat)
      .reduce((t, v) => t + v)
    
    println(s"Revenu pour la commande $orderId : $orderRevenue")
  }
}