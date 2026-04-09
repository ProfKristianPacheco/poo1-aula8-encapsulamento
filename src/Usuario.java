public class Usuario {
    //ATRIBUTOS DE CLASSE
    private String login;
    private String senha;
    private String email;
    private boolean ativo;

    public boolean validarLogin(String loginInformado, String senhaInformada){
        //POSSO FAZER COM IF
//        if(login.equalsIgnoreCase(loginInformado) && senha.equals(senhaInformada)){
//            return true;
//        }
        //return false

        //POSSO FAZER SEM IF
        return login.equalsIgnoreCase(loginInformado) && senha.equals(senhaInformada);
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        if(login.isEmpty()){
           return;
        }else{
            this.login = login;
        }

    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
