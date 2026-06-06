package sistema;



import dado.Jogo;
import dao.JogoDao;
import produto.JogarDado;
import produto.ProduDado;

public class Principal {

    public static void main(String[] args) {

        
        JogarDado dado = new JogarDado(20);
        System.out.println(dado.getNumero());

        for ( int i=0; i<=5; i++){
            System.out.println(dado.rodarDado());
        }
        ProduDado pd1 = new ProduDado(300, "SuperDado", 59.90,20,"Vermelho cromado");

        System.out.println(pd1.modeloEstoque());

        pd1.dimimuirEstoque(30);


    }



}