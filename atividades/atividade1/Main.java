/**Exercício 1 */

class Livro {
    String titulo;
    String autor;

    Livro() {
        this.titulo = "Título padrão";
        this.autor = "Autor padrão";
    }
    
    Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    void mostrarDados() {
        System.out.println("Título: " + titulo + ", Autor: " + autor);
    }
}

// Exercício 2 e 3
class Pessoa {
    protected String nome;
    protected int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}

class Aluno extends Pessoa {
    private String matricula;

    Aluno(String nome, int idade, String matricula) {
        super(nome, idade); 
        this.matricula = matricula;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    void mostrarDados() {
        System.out.println("Nome: " + nome + ", Idade: " + idade + ", Matrícula: " + matricula);
    }
}

// Exercício 4
class Animal {
    void emitirSom() {
        System.out.println("Som de animal");
    }
}

class Cachorro extends Animal {
    @Override
    void emitirSom() {
        System.out.println("Au au");
    }
}

class Gato extends Animal {
    @Override
    void emitirSom() {
        System.out.println("Miau");
    }
}

// Exercício 5
class Calculadora {
    int somar(int a, int b) {
        return a + b;
    }

    double somar(double a, double b) {
        return a + b;
    }

    int somar(int a, int b, int c) {
        return a + b + c;
    }
}

// Exercício 6
class ContaBancaria {
    private int numero;

    ContaBancaria(int numero) {
        this.numero = numero;
    }

    public int getNumero() { return numero; }

    @Override
    public String toString() {
        return "ContaBancaria{numero=" + numero + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContaBancaria other = (ContaBancaria) obj;
        return numero == other.numero;
    }
}

// Main para todos os exercícios
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Exercício 1 ===");
        Livro livro1 = new Livro();
        Livro livro2 = new Livro("1984", "George Orwell");
        livro1.mostrarDados();
        livro2.mostrarDados();

        System.out.println("\n=== Exercício 2 e 3 ===");
        Aluno aluno = new Aluno("João", 20, "12345");
        aluno.mostrarDados();
        aluno.setNome("Maria");
        aluno.setIdade(21);
        aluno.setMatricula("67890");
        System.out.println("Após alteração:");
        aluno.mostrarDados();

        System.out.println("\n=== Exercício 4 ===");
        Animal[] animais = {new Cachorro(), new Gato()};
        for (Animal a : animais) {
            a.emitirSom();
        }

        System.out.println("\n=== Exercício 5 ===");
        Calculadora calc = new Calculadora();
        System.out.println("Soma 2 inteiros: " + calc.somar(2, 3));
        System.out.println("Soma 2 doubles: " + calc.somar(2.5, 3.7));
        System.out.println("Soma 3 inteiros: " + calc.somar(1, 2, 3));

        System.out.println("\n=== Exercício 6 ===");
        ContaBancaria c1 = new ContaBancaria(1001);
        ContaBancaria c2 = new ContaBancaria(1001);
        System.out.println("c1: " + c1);
        System.out.println("c1.equals(c2): " + c1.equals(c2));
    }
}

