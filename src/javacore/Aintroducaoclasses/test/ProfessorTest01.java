package javacore.Aintroducaoclasses.test;

import javacore.Aintroducaoclasses.dominio.Professor;

public class ProfessorTest01 {
    public static void main(String[] args) {
        Professor prof = new Professor();
        prof.nome = "Joao";
        prof.sexo = 'M';
        prof.idade = 20;

        System.out.println("Nome: " + prof.nome + "\nSexo: " + prof.sexo + "\nIdade: " + prof.idade );
    }
}
