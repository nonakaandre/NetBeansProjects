package dado;

import java.util.Random;

public class JogarDado {
    private int numero;
    private int qntNum;

    public int rodarDado() {
        Random random = new Random();
        setNumero(random.nextInt(getQntNum())+1);
        return getNumero();
    }

    public JogarDado(int qntNum) {
        setQntNum(qntNum);
        rodarDado();
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getQntNum() {
        return qntNum;
    }

    public void setQntNum(int qntNum) {
        if (qntNum > 0 )
        this.qntNum = qntNum;
    }
}