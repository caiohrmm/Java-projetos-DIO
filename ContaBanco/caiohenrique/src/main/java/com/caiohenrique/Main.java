package com.caiohenrique;

public class Main {
    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.US);
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        scanner.useLocale(java.util.Locale.US);

        ContaTerminal conta = new ContaTerminal();

        System.out.println("Por favor, digite o número da Agência!");
        conta.agencia = scanner.nextLine();

        System.out.println("Por favor, digite o número da Conta!");
        while (!scanner.hasNextInt()) {
            System.out.println("Número inválido. Digite um número inteiro para a Conta:");
            scanner.next();
        }
        conta.numero = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Por favor, digite o Nome do Cliente!");
        conta.nomeCliente = scanner.nextLine();

        System.out.println("Por favor, digite o Saldo (use ponto como separador decimal)!");
        while (!scanner.hasNextDouble()) {
            System.out.println("Valor inválido. Digite um número (use ponto como separador decimal):");
            scanner.next();
        }
        conta.saldo = scanner.nextDouble();

        String mensagem = "Olá ".concat(conta.nomeCliente)
                .concat(", obrigado por criar uma conta em nosso banco, sua agência é ")
                .concat(conta.agencia)
                .concat(", conta ")
                .concat(String.valueOf(conta.numero))
                .concat(" e seu saldo ")
                .concat(String.valueOf(conta.saldo))
                .concat(" já está disponível para saque");

        System.out.println(mensagem);

        scanner.close();
    }
}