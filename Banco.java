import java.util.Scanner;

public class Banco {
    int numero;
    String titular;
    double saldo;
    String agencia;
    String cpf;
    String senha;
    String nome;

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        saldo -= valor;
    }

    public void transferir(double valor, Banco destino) {
        saldo -= valor;
        destino.saldo += valor;
    }

    public void mostrarDados() {
        System.out.println("Numero: " + numero);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Agencia: " + agencia);
        System.out.println("CPF: " + cpf);
        System.out.println("Senha: " + senha);
    }

    public void mostrarNome() {
        System.out.println("Nome: " + nome);
    }

    public Banco(int numero, String titular, double saldo, String agencia, String cpf, String senha, String nome) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.agencia = agencia;
        this.cpf = cpf;
        this.senha = senha;
        this.nome = nome;
    }

    public Banco() {
        super();
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Banco{" + "numero=" + numero + ", titular=" + titular + ", saldo=" + saldo + ", agencia=" + agencia + ", cpf=" + cpf + ", senha=" + senha + ", nome=" + nome + '}';
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Banco conta = new Banco(1, "Paulo", 1000.0, "001", "123.456.789-00", "123", "Paulo123");
        int tentativas = 0;
        boolean logado = false;

        while (tentativas < 3 && !logado) {
            System.out.println("Digite o login:");
            String login = scanner.nextLine();
            System.out.println("Digite a senha:");
            String senha = scanner.nextLine();

            if (login.equals("Paulo123") && senha.equals("123")) {
                logado = true;
                System.out.println("Login realizado com sucesso!");
            } else {
                tentativas++;
                System.out.println("Login ou senha incorretos. Tentativas restantes: " + (3 - tentativas));
            }
        }

        if (logado) {
            int opcao = 0;
            while (opcao != 4) {
                System.out.println("\n1 - Depositar");
                System.out.println("2 - Sacar");
                System.out.println("3 - Transferir");
                System.out.println("4 - Sair");
                System.out.print("Escolha uma opção: ");

                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.print("Valor para deposito: ");
                        double valorDeposito = scanner.nextDouble();
                        conta.depositar(valorDeposito);
                        System.out.println("Saldo atual: " + conta.getSaldo());
                        break;

                    case 2:
                        System.out.print("Valor para saque: ");
                        double valorSaque = scanner.nextDouble();
                        if (valorSaque <= conta.getSaldo()) {
                            conta.sacar(valorSaque);
                            System.out.println("Saldo atual: " + conta.getSaldo());
                        } else {
                            System.out.println("Saldo insuficiente");
                        }
                        break;

                    case 3:
                        Banco contaDestino = new Banco(2, "Destino", 0.0, "002", "987.654.321-00", "456", "Destino");
                        System.out.print("Valor para transferência: ");
                        double valorTransf = scanner.nextDouble();
                        if (valorTransf <= conta.getSaldo()) {
                            conta.transferir(valorTransf, contaDestino);
                            System.out.println("Transferência realizada");
                            System.out.println("Saldo atual: " + conta.getSaldo());
                        } else {
                            System.out.println("Saldo insuficiente");
                        }
                        break;

                    case 4:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida");
                }
            }
        } else {
            System.out.println("Número máximo de tentativas excedido. Sistema encerrado.");
        }
        scanner.close();
    }
}