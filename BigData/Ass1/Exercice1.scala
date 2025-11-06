object Exercice {
  
  

  // Fonction originale : somme des nombres
  def sum(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element
    }
    total
  }

  // 1. Somme des nombres au carré
  def sumSquares(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element
    }
    total
  }

  // 2. Somme des nombres au cube
  def sumCubes(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element * element
    }
    total
  }

  // 3. Somme des nombres multipliés par 2
  def sumDoubled(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * 2
    }
    total
  }



  // Fonction générique qui prend une fonction en paramètre
  def sum2(func: Int => Int, lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += func(element)
    }
    total
  }

  // Fonction identité
  def id(i: Int) = i

  // Fonction pour calculer le carré
  def square(i: Int) = i * i

  // Fonction pour calculer le cube
  def cube(i: Int) = i * i * i

  // Fonction pour doubler
  def doubled(i: Int) = i * 2

  // ============================================
  // MAIN : Exécution et tests
  // ============================================

  def main(args: Array[String]): Unit = {
    
    println("=" * 50)
    println("PARTIE A : Approche directe")
    println("=" * 50)
    println(s"sum(1, 10) = ${sum(1, 10)}")
    println(s"sumSquares(1, 10) = ${sumSquares(1, 10)}")
    println(s"sumCubes(1, 10) = ${sumCubes(1, 10)}")
    println(s"sumDoubled(1, 10) = ${sumDoubled(1, 10)}")

    println("\n" + "=" * 50)
    println("PARTIE B : Approche fonctionnelle")
    println("=" * 50)
    println(s"sum2(id, 1, 10) = ${sum2(id, 1, 10)}")
    println(s"sum2(square, 1, 10) = ${sum2(square, 1, 10)}")
    println(s"sum2(cube, 1, 10) = ${sum2(cube, 1, 10)}")
    println(s"sum2(doubled, 1, 10) = ${sum2(doubled, 1, 10)}")

    println("\n" + "=" * 50)
    println("BONUS : Avec fonctions anonymes (lambdas)")
    println("=" * 50)
    println(s"sum2(i => i, 1, 10) = ${sum2(i => i, 1, 10)}")
    println(s"sum2(i => i * i, 1, 10) = ${sum2(i => i * i, 1, 10)}")
    println(s"sum2(i => i * i * i, 1, 10) = ${sum2(i => i * i * i, 1, 10)}")
    println(s"sum2(i => i * 2, 1, 10) = ${sum2(i => i * 2, 1, 10)}")
  }
}