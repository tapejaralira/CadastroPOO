package model;

import java.io.*;
import java.util.ArrayList;

public class PessoaJuridicaRepo {
    // Lista privada para armazenar as pessoas jurídicas
    private ArrayList<PessoaJuridica> listaPessoaJuridica = new ArrayList<>();

    public void inserir(PessoaJuridica pj) {
        listaPessoaJuridica.add(pj);
    }

    public void alterar(PessoaJuridica pj) {
        for (int i = 0; i < listaPessoaJuridica.size(); i++) {
            if (listaPessoaJuridica.get(i).getId() == pj.getId()) {
                listaPessoaJuridica.set(i, pj);
                break;
            }
        }
    }

    public void excluir(int id) {
        listaPessoaJuridica.removeIf(pj -> pj.getId() == id);
    }

    public PessoaJuridica obter(int id) {
        for (PessoaJuridica pj : listaPessoaJuridica) {
            if (pj.getId() == id) {
                return pj;
            }
        }
        return null;
    }

    public ArrayList<PessoaJuridica> obterTodos() {
        return listaPessoaJuridica;
    }

    // Método para salvar os dados em um arquivo binário
    public void persistir(String nomeArquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(listaPessoaJuridica);
        }
    }

    // Método para recuperar os dados do arquivo binário
    public void recuperar(String nomeArquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            listaPessoaJuridica = (ArrayList<PessoaJuridica>) ois.readObject();
        }
    }
}