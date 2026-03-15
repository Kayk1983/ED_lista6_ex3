package controller;


public class Ordenar_Quick {
      public Ordenar_Quick() {
    	  super();
      }
	public int[] quicksort (int []vetor, int inicio, int fim) {
		if(fim>inicio) {
			int pivofixo = dividir(vetor,inicio,fim);
			quicksort(vetor,inicio,pivofixo -1);// div esuqerda
			quicksort(vetor,pivofixo + 1, fim); // div direita
		}
		return vetor;
	}
	
	
	private int dividir(int[] vetor, int inicio, int fim ) {
		int pivo = vetor[inicio];
		int ponteiroEsquerda =  inicio + 1;
		int ponteiroDireita = fim;
		 
		
		while(ponteiroEsquerda <=ponteiroDireita) {
			while(ponteiroEsquerda <= ponteiroDireita && vetor[ponteiroEsquerda] <= pivo) {
				ponteiroEsquerda++;
			}
			while(ponteiroDireita>= ponteiroEsquerda  && vetor[ponteiroDireita] > pivo) {
				ponteiroDireita--;
			}
			if(ponteiroEsquerda < ponteiroDireita) {
				trocar(vetor,ponteiroEsquerda, ponteiroDireita);
				ponteiroEsquerda++;
				ponteiroDireita--;
			}
		}
		trocar(vetor, inicio, ponteiroDireita);
		return ponteiroDireita;
	}
	 
	
	private void trocar(int[] vetor,int i, int j) {
		int aux = vetor[i];
		vetor[i] = vetor[j];
		vetor[j] = aux;
	}
	
}