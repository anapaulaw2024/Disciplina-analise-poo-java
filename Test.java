//chamada por valor
//tipos primitivos sao passados por valor
/*class Test{
    //este metodo nao causa alteraçoes usados na chamada
    void noChange(int i, int j){
        i = i + j;
        j = -j;
    }
}

void main(String[] args) {
    Test ob = new Test();
    int a 15;
    int b = 20;
    System.out.println("a e b antes da chamada: "+a +" " + b);
    ob.noChange(a,b);
    System.out.println("a e b depois da chamada: "+a +" " + b);
}*/

//chamada por referencia
//objetos sao passados por suas referencias
class Test {
    int a,b;
    Test (int i, int j){
        a = i;
        b = j;
    }
    /*Passa um objeto. Agora, os valores ob.a
    e o.b b do objeto usados na chamada sao alterados
     */
    void change (Test ob){
        ob.a = ob.a+ob.b;
        ob.b = -ob.b;
    }
    class PassObjRef{
        static void main(String[] args) {
            Test ob = new Test(15,20);
            System.out.println("ob.a e ob.b antes da chamada: "+ob.a +" " + ob.b);
            ob.change(ob);
            System.out.println("ob.a e ob.b depois da chamada: "+ob.a +" " + ob.b);
        }
    }
}