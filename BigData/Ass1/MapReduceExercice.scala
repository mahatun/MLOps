import scala.io.Source

object MapReduceExercice {
  def main(args: Array[String]): Unit = {
    
    println("=" * 60)
    println("PARTIE 1 : MapReduce simple sur nombres [1-100]")
    println("=" * 60)
    
    // ÉTAPE 1 : Créer une liste de 1 à 100
    println("\nÉTAPE 1 : Créer la liste de 1 à 100")
    val l = (1 to 100).toList
    println(s"Liste créée : ${l.take(10)}... (100 éléments)")
    
    // ÉTAPE 2 : Filtrer les nombres pairs
    println("\nÉTAPE 2 : Filtrer les nombres pairs")
    val f = l.filter(ele => ele % 2 == 0)
    println(s"Nombres pairs : ${f.take(10)}... (${f.length} éléments)")
    
    // ÉTAPE 3 : Calculer le carré de chaque nombre
    println("\nÉTAPE 3 : Calculer le carré de chaque nombre")
    val m = f.map(rec => rec * rec)
    println(s"Carrés : ${m.take(10)}... (${m.length} éléments)")
    
    // ÉTAPE 4 : Calculer la somme avec reduce
    println("\nÉTAPE 4 : Calculer la somme avec reduce")
    val r = m.reduce((total, element) => total + element)
    println(s"Somme avec reduce : $r")
    
    // ÉTAPE 5 : Calculer la somme avec une boucle for
    println("\nÉTAPE 5 : Calculer la somme avec boucle for")
    var total = 0
    for(e <- m) total += e
    println(s"Somme avec boucle for : $total")
    
    // ÉTAPE 6 : Calculer la somme avec .sum
    println("\nÉTAPE 6 : Calculer la somme avec .sum")
    val r2 = m.sum
    println(s"Somme avec .sum : $r2")
    
    println("\n" + "=" * 60)
    println("PARTIE 2 : MapReduce sur données réelles (fichier)")
    println("=" * 60)
    
    // ÉTAPE 7 : Lire le fichier
    println("\nÉTAPE 7 : Lire le fichier 'part-00000'")
    val orderItems = Source.fromFile("part-00000").getLines.toList
    println(s"Fichier lu : ${orderItems.length} lignes")
    println(s"Première ligne : ${orderItems(0)}")
    
    // ÉTAPE 8 : Filtrer les commandes du produit numéro 2
    println("\nÉTAPE 8 : Filtrer les commandes du produit numéro 2")
    val orderItemsFilter = orderItems.filter(
      orderItem => orderItem.split(",")(1).toInt == 2
    )
    println(s"Commandes filtrées : ${orderItemsFilter.length} lignes")
    println(s"Exemple : ${orderItemsFilter(0)}")
    
    // ÉTAPE 9 : Extraire les prix (5ème colonne, index 4)
    println("\nÉTAPE 9 : Extraire les prix (colonne 5, index 4)")
    val orderItemsMap = orderItemsFilter.map(
      orderItem => orderItem.split(",")(4).toFloat
    )
    println(s"Prix extraits : ${orderItemsMap.length} prix")
    println(s"Premiers prix : ${orderItemsMap.take(5)}")
    
    // ÉTAPE 10 : Calculer la somme des prix avec reduce
    println("\nÉTAPE 10 : Calculer la somme des prix avec reduce")
    val sumPrices = orderItemsMap.reduce((total, price) => total + price)
    println(s"Somme des prix (reduce) : $sumPrices")
    
    // BONUS : Autres façons de calculer la somme
    println("\nBONUS : Autres façons de calculer la somme")
    val sumPrices2 = orderItemsMap.sum
    println(s"Somme des prix (.sum) : $sumPrices2")
    
    // Combiné en une seule ligne
    println("\nCOMBINÉ en une seule ligne :")
    val result = Source.fromFile("part-00000").getLines.toList
      .filter(orderItem => orderItem.split(",")(1).toInt == 2)
      .map(orderItem => orderItem.split(",")(4).toFloat)
      .sum
    println(s"Résultat final : $result")
  }
}