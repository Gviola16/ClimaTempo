public class Main{
    public static void main(String[] args)
    {
// vetores criados simplesmente para testar a classe
        double[] chuva = { 5.34, 2.34, 0.0, 0.0, 3.23, 0.0, 2.42 };
        double[] pressao = { 99.3, 95.34, 101.3, 98.42, 103.4, 100.0, 102.87 };
        ClimaTempo ct = new ClimaTempo();
        ct.setPluviosidade(chuva);
        ct.setPressao(pressao);
// deve resultar 5.34
        System.out.printf("Máxima pluvial: %.2f\n", ct.calcularMaximaPluvial());
// deve resultar ~ 1.904
        System.out.printf("Média pluvial: %.2f\n", ct.calcularMediaPluvial());
// deve resultar 95.34
        System.out.printf("Pressão mínima: %.2f\n", ct.calcularPressaoMinima());
    }
}
//RESPOSTAS DAS QUESTÔES:

//a) Atributos- Pluviosidade e pressão. Métodos- setPluviosidade, setPressao, calcularMediaPluvial, calcularMaximaPluvial
                                                                                              //e  calcularPressaoMinima.

//b) Não possui. É necessario iniciar os atributos por meio dos seters.

//c)Sim, como não há necessidade de restringir os valores dos atributos, o uso do private não se faz necessesario.

//d)Pois os valores estão publicos, logo poderiam ser manipulados na main sem o uso de getters.

//e)👍

//f)👍