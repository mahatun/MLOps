
class Order(orderId: Int, orderDate: String, orderCustomerId: Int, orderStatus: String) {
  println("Je suis dans le constructeur")
  
  override def toString = "Order("+ orderId+ ","+ orderDate + ","+ orderCustomerId + ","+ orderStatus +")"
}



class Order2(val orderId: Int, val orderDate: String, val orderCustomerId: Int, val orderStatus: String) {
  println("Je suis dans le constructeur")
  
  override def toString = "Order("+ orderId+ ","+ orderDate + ","+ orderCustomerId + ","+ orderStatus +")"
}



class Order3(var orderId: Int, var orderDate: String, var orderCustomerId: Int, var orderStatus: String) {
  println("Je suis dans le constructeur")
  
  override def toString = "Order("+ orderId+ ","+ orderDate + ","+ orderCustomerId + ","+ orderStatus +")"
}



object TestOrder {
  def main(args: Array[String]): Unit = {
    
    println("=" * 60)
    println("TEST 1 : Classe Order (sans val)")
    println("=" * 60)
    var order1 = new Order(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println(s"Affichage : $order1")
    
    println("\n=> Essai d'accès à order1.orderId :")
    try {
      println(order1.orderId)
    } catch {
      case e: Exception => println("ERREUR : orderId n'est pas accessible (private par défaut)")
    }
    
    println("\n" + "=" * 60)
    println("TEST 2 : Classe Order2 (avec val)")
    println("=" * 60)
    var order2 = new Order2(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println(s"Affichage : $order2")
    println(s"Accès à order2.orderId : ${order2.orderId}")
    
    println("\n=> Essai de modification : order2.orderId = 2")
    try {
      order2.orderId = 2
      println("Modification réussie")
    } catch {
      case e: Exception => println("ERREUR : Impossible de modifier (val = immuable)")
    }
    
    println("\n" + "=" * 60)
    println("TEST 3 : Classe Order3 (avec var)")
    println("=" * 60)
    var order3 = new Order3(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println(s"Affichage : $order3")
    println(s"Avant modification - order3.orderId : ${order3.orderId}")
    
    println("\n=> Modification : order3.orderId = 2")
    order3.orderId = 2
    println(s"Après modification - order3.orderId : ${order3.orderId}")
    println(s"Affichage après modif : $order3")
  }
}