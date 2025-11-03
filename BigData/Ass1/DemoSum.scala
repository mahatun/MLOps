object DemoSum {

  // Version "classique" (impérative) donnée dans l'énoncé
  def sum(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element
    }
    total // pas besoin de return
  }

  // a) Fonctions demandées en se basant sur sum
  def sumSquares(lb: Int, ub: Int) = {
    var total = 0
    for (e <- lb to ub) {
      total += e * e
    }
    total
  }

  def sumCubes(lb: Int, ub: Int) = {
    var total = 0
    for (e <- lb to ub) {
      total += e * e * e
    }
    total
  }

  def sumTimes2(lb: Int, ub: Int) = {
    var total = 0
    for (e <- lb to ub) {
      total += 2 * e
    }
    total
  }

  // Version fonctionnelle (HOF) de l'énoncé
  // prend une fonction Int => Int et somme f(e) sur l'intervalle [lb, ub]
  def sum2(func: Int => Int, lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += func(element)
    }
    total
  }

  // Une identité (comme dans l'énoncé)
  def id(i: Int) = i

  // b) Refaire (a) en n’utilisant que des fonctions passées à sum2
  // Définition des transformations
  def square(i: Int) = i * i
  def cube(i: Int)   = i * i * i
  def times2(i: Int) = 2 * i

  // Enveloppes pratiques qui appellent sum2
  def sumSquares_v2(lb: Int, ub: Int) = sum2(square, lb, ub)
  def sumCubes_v2(lb: Int, ub: Int)   = sum2(cube,   lb, ub)
  def sumTimes2_v2(lb: Int, ub: Int)  = sum2(times2, lb, ub)

  // Démo rapide
  def main(args: Array[String]) = {
    println("sum(1,10)                = " + sum(1, 10))                 // 55
    println("sumSquares(1,3)          = " + sumSquares(1, 3))           // 1^2+2^2+3^2 = 14
    println("sumCubes(1,3)            = " + sumCubes(1, 3))             // 1+8+27 = 36
    println("sumTimes2(1,3)           = " + sumTimes2(1, 3))            // 2+4+6 = 12

    // Appels via sum2 (fonctionnel)
    println("sum2(id,1,10)            = " + sum2(id, 1, 10))            // 55
    println("sumSquares_v2(1,3)       = " + sumSquares_v2(1, 3))        // 14
    println("sumCubes_v2(1,3)         = " + sumCubes_v2(1, 3))          // 36
    println("sumTimes2_v2(1,3)        = " + sumTimes2_v2(1, 3))         // 12

    // Ou directement avec des lambdas anonymes
    println("sum2(i => i*i, 1, 3)     = " + sum2(i => i * i, 1, 3))     // 14
    println("sum2(i => i*i*i,1, 3)    = " + sum2(i => i * i * i, 1, 3)) // 36
    println("sum2(i => 2*i, 1, 3)     = " + sum2(i => 2 * i, 1, 3))     // 12
  }
}
