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
                }
            }
    }
}
