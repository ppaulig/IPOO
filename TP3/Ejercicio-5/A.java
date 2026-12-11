class A{
 private B a1;
 private int a2;
 public A (B p1, int p2) {
    a1 = p1;
    a2 = p2;
 }
 public B obtenerA1(){
    return a1;
 }
 public int obtenerA2(){
    return a2;
 }
 public A clone () {
    return new A(a1.clone(), a2);
 }
 public boolean equals(A p) {
    return(a1.equals(p.obtenerA1()) && a2 == p.obtenerA2());
 }
 public void copy(A a) {
   if (a != null) {
      a2 = a.obtenerA2();

      if (a1 != null) {
         B bdea = a.obtenerA1();

         C cdea = bdea.obtenerB1().clone();

         a1 = new B(cdea, bdea.obtenerB2());
      }
   }
 }
}