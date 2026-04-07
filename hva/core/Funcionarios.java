package hva.core;
import java.io.*;

import hva.core.exception.NoResponsibilityExceptionCore;


public abstract class Funcionarios implements Serializable {
    private String _idFuncionario;
    private String _nome;
    private Hotel _hotel;

    public Funcionarios(String idFuncionario, String nome, Hotel hotel) {
        _idFuncionario = idFuncionario;
        _nome = nome;
        _hotel = hotel;
    }

    public Hotel getHotel() {
        return _hotel;
    }

    public String getIdFuncionario() {
        return _idFuncionario;
    }

    public String getNomeFuncionario() {
        return _nome;
    }

    public abstract void atribuirResponsabilidade(String Idresp) throws NoResponsibilityExceptionCore;

    public abstract void removerResponsabilidade(String idResp) throws NoResponsibilityExceptionCore;

    public abstract double calculaSatisfacao();

    @Override
    public abstract String toString();
}

