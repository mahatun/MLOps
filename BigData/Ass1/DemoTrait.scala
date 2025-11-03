trait Equal {
  def isEqual(x: Any): Boolean
  def isNotEqual(x: Any): Boolean = !isEqual(x)
}

class Point(val x: Int, val y: Int) extends Equal {
  def isEqual(obj: Any): Boolean = {
    obj.isInstanceOf[Point] &&
    obj.asInstanceOf[Point].x == x &&
    obj.asInstanceOf[Point].y == y
  }
}

object Demo {
  def main(args: Array[String]) = {
    val p1 = new Point(2, 3)
    val p2 = new Point(2, 4)
    val p3 = new Point(3, 3)

    println(p1.isNotEqual(p2)) // true
    println(p1.isNotEqual(p3)) // true
    println(p1.isNotEqual(2))  // true
  }
}
