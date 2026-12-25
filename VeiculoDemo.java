class Veiculo {
    int passageiros;
    int capCombustivel;
    int kmpl;
}
//esta classe declara um obj do tipo Veiculo
class VeiculoDemo{
    static void main(String[] args) {
        Veiculo van = new Veiculo();
        int range;
        //atribui valores ao campo da van
        van.passageiros = 7;
        van.capCombustivel = 50;
        van.kmpl = 12;
        /*calcula a autonomia presumindo
        um tanque cheio de gasolina
         */
        range = van.capCombustivel * van.kmpl;
        System.out.println("A van pode levar "+van.passageiros+"passageiros com um alcance de "
                +range+"km de distancia.")
    }
}