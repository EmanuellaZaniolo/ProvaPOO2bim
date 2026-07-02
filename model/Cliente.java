package model;
public class Cliente extends Pessoa {
   private String cpf;

   public String getCpf() {
    return cpf;
   }

   public void setCpf(String cpf) {
        if (cpf == null || cpf.length() != 11) {
         System.out.println("cpf invalido, deve conter 11 digitos numéricos");
        }
        this.cpf = cpf;
   }
}