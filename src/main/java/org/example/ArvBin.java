package org.example;

import java.util.Comparator;

public class ArvBin<T> {
    private No<T> raiz;
    private Comparator<T> comp;

    public void adicionar(T valor){
        boolean inserido = false;
        No<T> novo = new No<T>();
        No<T> aux = this.raiz;
        if (this.raiz == null)
            this.raiz = novo;
        else
            while(!inserido){
                if(comp.compare(novo.getValor(),aux.getValor())< 0){
                    if(aux.getFE() == null){
                        aux.setFE(novo);
                        inserido = true;

                    }else{
                        aux = aux.getFE();
                    }
                } else{
                    if(aux.getFD() == null){
                        aux.setFD((novo));
                        inserido = true;
                    }else{
                        aux = aux.getFD();
                    }
                }
            }
    }

    public void remover(T valor){
        No<T> aux = this.raiz;

        boolean achado = false;
        if(this.raiz == null)
            System.out.println("Árvore vazia");
        else{
            while(!achado){
                if(aux.getValor() == this.raiz.getValor()){
                    // tem que verificar se tem filho
                    this.raiz = null;
                }
                if(aux.getValor().equals(valor)){
                    // verificar filhos
                    aux = aux.getFE();
                }
            }
                }
            }

}
