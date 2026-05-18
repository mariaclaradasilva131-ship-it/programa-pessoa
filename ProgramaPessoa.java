public class ProgramaPessoa {
    public static void main(String[] args) {
        
        PessoaFisica pf = new PessoaFisica();
        pf.setNome("Antonio João");
        pf.setDataNasc("13/11/1989");
        pf.setCpf("123.456.789-00");
        pf.setSexo('M');

        PessoaJuridica pj = new PessoaJuridica();
        pj.setNome("Empresa XPTO");
        pj.setDataNasc("13/11/1989");
        pj.setCnpj("12.345.678/0001-99");

        System.out.println("Pessoa Física");
        System.out.println("Nome: " + pf.getNome());
        System.out.println("Data Nascimento: " + pf.getDataNasc());
        System.out.println("CPF: " + pf.getCpf());
        System.out.println("Sexo: " + pf.getSexo());
        System.out.println("Pessoa Juridica");
        System.out.println("Nome: " + pj.getNome());
        System.out.println("Data Nascimento: " + pj.getDataNasc());
        System.out.println("CNPJ: " + pj.getCnpj());
    }
}