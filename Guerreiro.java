import java.util.Random;


public class Guerreiro{
    private int codigo;
    private String nome;
    private int energia;

    public Guerreiro(int codigo, String nome){
        this.codigo = codigo;
        this.nome = nome;
        this.energia = 5;
    }

    public int getEnergia(){
        return energia;
    }

    public void incremento(){
        this.energia +=1;
        System.out.println("Adicionado +1 em energia!");
    }

    public void decremento(){
        if(energia > 0){
            this.energia -= 1;
            System.out.println("Energia perde 1!");
        } else{
            System.out.println("numero minimo de energia");
        }
    }

    public void alimentar(){
        incremento();
    }


    public int atacar(){
        Random gerador = new Random();
        return gerador.nextInt(2);
    }

    public void lutar(Guerreiro oponente){
        System.out.println("Iniciando luta...");
        while(this.energia > 0 && oponente.energia > 0){
            System.out.println("Você ataca...");
            if(this.atacar() == 1){
                System.out.println("Seu ataque foi bem sucedido!");
                oponente.decremento();
                System.out.printf("\nVocê: %d x %d Oponente\n", this.energia, oponente.energia);
            } else{
                System.out.println("Seu ataque não teve sucesso.");

            }

            System.out.println("vez do oponente...");
            if(oponente.atacar() == 1){
                System.out.println("O ataque do oponente foi bem sucedido!");
                this.decremento();
                System.out.printf("\nVocê: %d x %d Oponente\n", this.energia, oponente.energia);
            } else{
                System.out.println("o ataque do oponente não teve sucesso.");
                

            }
            
            
        }
        
        if(this.energia == 0){
            System.out.println("você foi derrotado!");
        } else if(oponente.energia == 0){
            System.out.println("Você Venceu!!");
        }else{
            System.out.println("A luta continua!");
        }




    }



    public void Recursivo(Guerreiro oponente) {
        if(this.energia <= 0 || oponente.energia <= 0){
            if(this.energia <= 0 && oponente.energia <= 0){
                System.out.println("Empate!");
            } else if(this.energia <= 0){
                System.out.println(oponente.nome + " ganhou!");
            } else {
                System.out.println(this.nome + " ganhou!");
            }
            return;
        }

        if(this.atacar() == 1){
            System.out.println(this.nome + " atacou com sucesso!");
            oponente.decremento();
        } else {
            System.out.println(this.nome + " falhou no ataque.");
        }

        if(oponente.energia > 0){
            if(oponente.atacar() == 1){
                System.out.println(oponente.nome + " atacou com sucesso!");
                this.decremento();
            } else {
                System.out.println(oponente.nome + " falhou no ataque.");
            }
        }

        Recursivo(oponente);
    }


        @Override
        public String toString() {
            return "Guerreiro {" +
                "Código: " + codigo +
                ", Nome: " + nome +
                ", Energia: " + energia +
                "}";
        }
}