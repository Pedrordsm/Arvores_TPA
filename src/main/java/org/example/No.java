package org.example;

public class No<T> {
    private No<T> folhaEsq, folhaDir;
    private T valor;

    public No<T> getFE(){
        return this.folhaEsq;
    }
    public No<T> getFD(){
        return this.folhaDir;
    }

    public T getValor(){
        return this.valor;
    }
    public void setFE(No<T> n){
        this.folhaEsq = n;
    }
    public void setFD(No<T> n){
        this.folhaDir = n;
    }
    public void setValor(T v){
        this.valor = v;
    }
}
