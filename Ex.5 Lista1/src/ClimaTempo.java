class ClimaTempo
{
public double[] pluviosidade = new double [7];
public double[] pressao = new double [7];

public boolean setPluviosidade(double[] pl) {
    if (pl.length <= 7){
        this.pluviosidade = pl;
        return true;
    }
    //vetor cheio
    else{
        return false;
    }
}
public boolean setPressao(double[] pr) {
    if (pr.length <= 7){
        this.pressao = pr;
        return true;
    }
    //vetor cheio
    else{
        return false;
    }
}
public double calcularMediaPluvial() {
    double soma=0, cont=0;
    for (double aux : pluviosidade){
        soma += aux;
        cont++;
    }
    return soma/cont;
}
public double calcularMaximaPluvial() {
    double maior=0.0;
    for (double aux : pluviosidade){
        if (aux > maior){
            maior = aux;
        }
    }
    return maior;
}
public double calcularPressaoMinima() {
    double menor = pressao[0];
    for (double aux : pressao){
        if (aux < menor){
            menor = aux;
        }
    }
    return menor;
}
}
