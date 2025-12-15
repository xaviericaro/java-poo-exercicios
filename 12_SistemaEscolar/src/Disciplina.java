class Disciplina {
    String nome;
    String codigo;
    int cargaHoraria;
    String professor;
    double notaFinal;

    public Disciplina(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
        this.professor = "Nao definido";
        this.notaFinal = 0;
    }

    public Disciplina(String nome, String codigo, int cargaHoraria, String professor) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
        this.professor = professor;
        this.notaFinal = 0;
    }

    public void atribuirNota(double nota) {
        this.notaFinal = nota;
    }

    public void informacoes() {
        System.out.println("Disciplina: " + nome + " | Codigo: " + codigo + " | Carga Horaria: " + cargaHoraria + "h | Professor: " + professor + " | Nota Final: " + notaFinal);
    }

    public boolean aprovado() {
        return notaFinal >= 5;
    }
}

class DisciplinaPresencial extends Disciplina {

    public DisciplinaPresencial(String nome, String codigo, int cargaHoraria, String professor) {
        super(nome, codigo, cargaHoraria, professor);
    }

    public DisciplinaPresencial(String nome, String codigo, int cargaHoraria) {
        super(nome, codigo, cargaHoraria);
    }

    @Override
    public boolean aprovado() {
        return notaFinal >= 7;
    }
}


class DisciplinaOnline extends Disciplina {

    public DisciplinaOnline(String nome, String codigo, int cargaHoraria, String professor) {
        super(nome, codigo, cargaHoraria, professor);
    }

    public DisciplinaOnline(String nome, String codigo, int cargaHoraria) {
        super(nome, codigo, cargaHoraria);
    }

    @Override
    public boolean aprovado() {
        return notaFinal >= 6;
    }
}
