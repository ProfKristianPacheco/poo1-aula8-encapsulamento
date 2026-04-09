import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Usuario meuUsuario = new Usuario();
        Scanner teclado = new Scanner(System.in);

        //SIMULAR A TELA DE CADASTRO
        System.out.println("CADASTRO DE USUÁRIOS!");
        System.out.print("Informe o login do seu novo usuário: ");
        meuUsuario.setLogin(teclado.nextLine());
        System.out.print("Informe a senha do seu novo usuário: ");
        meuUsuario.setSenha(teclado.nextLine());
        System.out.print("Informe o e-mail do seu novo usuário: ");
        meuUsuario.setEmail(teclado.nextLine());
        meuUsuario.setAtivo(true);

        //SIMULAR A TELA DE LOGIN
        System.out.println("Tela de Login!");
        System.out.print("Informe o seu login: ");
        String loginInformado = teclado.nextLine();
        System.out.print("Informe a sua senha: ");
        String senhaInformada = teclado.nextLine();

        boolean loginValido = meuUsuario.validarLogin(loginInformado, senhaInformada);

        if(loginValido){
            System.out.println("Login realizado com sucesso!");
        }else{
            System.out.println("Credencias de login inválidas! ");
            System.out.println("Iremos enviar sua senha para " + meuUsuario.getEmail());
        }
    }
}