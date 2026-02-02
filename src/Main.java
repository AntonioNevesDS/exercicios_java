public class Main {
     public static void main(String[] args) {
        
        pessoa pessoa1 = new pessoa();
        pessoa1.setNome("João");
        pessoa1.setIdade(25);
        pessoa1.setPeso(70);
        pessoa1.setAltura(1.75f);
        
        pessoa pessoa2 = new pessoa();
        pessoa2.setNome("Maria"); 
        pessoa2.setIdade(30);
        pessoa2.setPeso(60);
        pessoa2.setAltura(1.65f);

        pessoa pessoa3 = new pessoa();
        pessoa3.setNome("Carlos"); 
        pessoa3.setIdade(28);
        pessoa3.setPeso(80);
        pessoa3.setAltura(1.80f);


         System.out.println(pessoa1);
         System.out.println(pessoa2);
         System.out.println(pessoa3);

     }
}
