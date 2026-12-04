mport java.util.Scanner;

    public class ControleFinanceiro {

        public static void main(String[] args) {

            System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));

               Scanner scanner = new Scanner(System.in);

    double saldo = 0, totalReceitas = 0, totalDespesas = 0, objetivoMeta = 0, guardadoMeta = 0;
    String historicoDespesas = "", nomeMeta = "Nenhuma meta definida";
    int opcao = 0;

    while (opcao != 6) {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("=== CONTROLE FINANCEIRO ===");
        System.out.println("1 - Adicionar Salário (Receita)\n2 - Pagar Despesa\n3 - Configurar Meta Financeira");
        System.out.println("4 - Guardar Dinheiro na Meta\n5 - Ver Resumo Financeiro\n6 - Sair");
        System.out.print("Escolha uma opção: ");
        opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1:
                System.out.print("Valor da receita: R$ ");
                double valorReceita = scanner.nextDouble();
                if (valorReceita <= 0) System.out.println("Erro: Valor inválido.");
                else {
                    saldo += valorReceita;
                    totalReceitas += valorReceita;
                    System.out.println("Sucesso!");
                }
                break;

            case 2:
                System.out.print("Nome da despesa: ");
                String nomeDespesa = scanner.nextLine();
                System.out.print("Valor: R$ ");
                double valorDespesa = scanner.nextDouble();
                
                if (valorDespesa <= 0) System.out.println("Erro: Valor inválido.");
                else if (valorDespesa > saldo) System.out.println("Erro: Saldo insuficiente.");
                else {
                    saldo -= valorDespesa;
                    totalDespesas += valorDespesa;
                    historicoDespesas += " - " + nomeDespesa + ": R$ " + valorDespesa + "\n";
                    System.out.println("Despesa paga!");
                }
                break;

            case 3:
                System.out.print("Nome da meta: ");
                nomeMeta = scanner.nextLine();
                System.out.print("Valor: R$ ");
                double valorMeta = scanner.nextDouble();
                
                if (valorMeta <= 0) System.out.println("Erro: Valor inválido.");
                else {
                    objetivoMeta = valorMeta;
                    System.out.println("Meta configurada!");
                }
                break;

            case 4:
                if (objetivoMeta <= 0) System.out.println("Erro: Configure uma meta primeiro.");
                else {
                    System.out.print("Valor para guardar: R$ ");
                    double valorGuardar = scanner.nextDouble();
                    if (valorGuardar <= 0) System.out.println("Erro: Valor inválido.");
                    else if (valorGuardar > saldo) System.out.println("Erro: Saldo insuficiente.");
                    else {
                        saldo -= valorGuardar;
                        guardadoMeta += valorGuardar;
                        System.out.println("Dinheiro guardado!");
                        if (guardadoMeta >= objetivoMeta) System.out.println("Parabéns, meta alcançada!");
                    }
                }
                break;

            case 5:
            case 6:
                double restante = objetivoMeta - guardadoMeta;
                if (restante < 0) restante = 0;

                double progresso = 0;
                if (objetivoMeta > 0) progresso = (guardadoMeta / objetivoMeta) * 100;

                String status = (objetivoMeta > 0 && guardadoMeta >= objetivoMeta) ? "Concluída!" : "Em andamento";

                System.out.println("\n=== RELATÓRIO FINAL ===");
                System.out.println("Receita Total: R$ " + totalReceitas);
                System.out.println("DESPESAS PAGAS:\n" + (historicoDespesas.isEmpty() ? " - Nenhuma" : historicoDespesas));
                System.out.println("Total Despesas: R$ " + totalDespesas);
                System.out.println("META: " + nomeMeta + " | Objetivo: R$ " + objetivoMeta + " | Guardado: R$ " + guardadoMeta);
                System.out.printf("Restante: R$ %.2f | Progresso: %.2f%% | Status: %s\n", restante, progresso, status);
                System.out.println("SALDO DISPONÍVEL: R$ " + saldo);
                
                if (opcao == 6) System.out.println("Sistema encerrado.");
                break;

            default: System.out.println("Opção inválida!");
        }
        if (opcao != 6) {
            System.out.print("\nPressione ENTER para voltar...");
            scanner.nextLine(); 
            scanner.nextLine();
        }
    }
    scanner.close();
}
}
