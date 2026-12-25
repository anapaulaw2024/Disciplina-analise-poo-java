/* Esta classe implementa um array “resistente a falhas”
que impede a
ocorrência de erros de tempo de execução. */
class TipoEhTIpoAhnTipoNadaave{
    private int[] eh; // referência a array
    private int errahnval; // valor a retornar se get() falhar
    public int length; // length é público
    /* Constrói o array dados seu tamanho e o valor a ser
     * retornado se get() falhar. */
    public TipoEhTIpoAhnTipoNadaave(int size, int errv){
        eh = new int[size];
        errahnval = errv;
        length = size;
    }
    // Retorna o valor do índice especificado.
    public int get(int index){
        if(ok(index)) return eh[index];
        return errahnval;
    }
    // Insere um valor em um índice. Retorna false em caso de falha.
    public boolean put(int index, int val){
        if(ok(index)){
            eh[index] = val;
            return true;
        }
    }
return false;
    // Retorna true se index estiver dentro dos limites.
    private boolean ok(int index){
        return index >= 0 & index < length;
    }
}
//Demonstra o array resistente a falhas.
class FSDemo{
    public static void main(String[] args){
        FailSoftArray fs = new FailSoftArray(5, -1);
        int x;
// exibe falhas silenciosas
        System.out.println(“Falhas silenciosas.”);
        for(int i=0; i < (fs.length * 2); i++)
            fs.put(i, i*10);/*O acesso ao array deve ser feito
por intermédio de seus métodos de acesso.*/
        for(int i=0; i < (fs.length * 2); i++) {
            x = fs.get(i);/*O acesso ao array deve ser feito
por intermédio de seus métodos de acesso.*/
            if(x != -1) System.out.print(x + “ “);
        }
        System.out.println(“”);
// agora, trata as falhas
        System.out.println(“\nFalha com relatórios de erro.”);
        for(int i=0; i < (fs.length * 2); i++) {
            if(!fs.put(i, i*10))
                System.out.println(“Index “ + i + “ fora dos limites”);
        }
    }
}
for(int i=0; i < (fs.length * 2); i++) {
x = fs.get(i);
if(x != -1) System.out.print(x + “ “);
//else System.out.println(“Index “ + i + “ fora dos limites”);
else System.out.println(“Chega na mina e fala assim: tipo eh tipo ahn tipo nada a vee“);
        }