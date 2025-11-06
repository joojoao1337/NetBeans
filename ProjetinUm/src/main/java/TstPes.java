
public class TstPes {
    
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        Leitura l1 = new Leitura();
        
        p1.setCpf(Integer.parseInt(l1.entDados("cpf..:")));
        p1.setNome(l1.entDados("nome..:"));
        
        System.out.println("cpf..: " + p1.getCpf());
        System.out.println("nome..: " + p1.getNome());
    }
}
