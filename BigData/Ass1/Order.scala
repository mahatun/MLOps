class Order(var orderId: Int, var orderDate: String, var orderCustomerId: Int, var orderStatus: String) {
  println("Je suis dans le constructeur")
  override def toString = "Order("+ orderId+ ","+ orderDate + ","+ orderCustomerId + ","+ orderStatus +")"
}