class CelulaDoidona {
   int elemento;
   CelulaDoidona prox;

   CelulaDoidona() {
      this(0);
   }

   CelulaDoidona(int elemento) {
      this.elemento = elemento;
      this.prox = null;
   }
}

class NoDoidona {
   int elemento;
   NoDoidona esq;
   NoDoidona dir;

   NoDoidona(int elemento) {
      this.elemento = elemento;
      this.esq = null;
      this.dir = null;
   }
}

class DoidonaSemTADsProntas {
   final int TAMT1 = 100;
   final int TAMT3 = 100;
   final int NULO = -0x7FFFFF;

   int[] t1;
   int[] t3;

   CelulaDoidona primeiroListaT2, ultimoListaT2;
   NoDoidona raizArvoreT2, raizArvoreT3;

   public DoidonaSemTADsProntas() {
      t1 = new int[TAMT1];
      t3 = new int[TAMT3];

      for (int i = 0; i < TAMT1; i++) {
         t1[i] = NULO;
      }
      for (int i = 0; i < TAMT3; i++) {
         t3[i] = NULO;
      }

      primeiroListaT2 = ultimoListaT2 = new CelulaDoidona();
      raizArvoreT2 = raizArvoreT3 = null;
   }

   public int hashT1(int elemento) {
      return Math.floorMod(elemento, TAMT1);
   }

   public int hashT2(int elemento) {
      return Math.floorMod(elemento, 3);
   }

   public int hashT3(int elemento) {
      return Math.floorMod(elemento, TAMT3);
   }

   public int rehashT3(int elemento) {
      return (hashT3(elemento) + 1) % TAMT3;
   }

   public void inserir(int elemento) {
      if (elemento == NULO) {
         System.out.println("ERRO!!!!");
         return;
      }

      if (pesquisar(elemento)) {
         System.out.println("ERRO!!!!");
         return;
      }

      int i = hashT1(elemento);

      if (t1[i] == NULO) {
         t1[i] = elemento;
      } else if (hashT2(elemento) == 0) {
         inserirT3(elemento);
      } else if (hashT2(elemento) == 1) {
         inserirLista(elemento);
      } else if (hashT2(elemento) == 2) {
         raizArvoreT2 = inserirArvore(raizArvoreT2, elemento);
      } else {
         System.out.println("ERRO!!!!");
      }
   }

   private void inserirT3(int elemento) {
      int i = hashT3(elemento);

      if (t3[i] == NULO) {
         t3[i] = elemento;
      } else {
         i = rehashT3(elemento);

         if (t3[i] == NULO) {
            t3[i] = elemento;
         } else {
            raizArvoreT3 = inserirArvore(raizArvoreT3, elemento);
         }
      }
   }

   private void inserirLista(int elemento) {
      ultimoListaT2.prox = new CelulaDoidona(elemento);
      ultimoListaT2 = ultimoListaT2.prox;
   }

   private NoDoidona inserirArvore(NoDoidona no, int elemento) {
      if (no == null) {
         no = new NoDoidona(elemento);
      } else if (no.elemento < elemento) {
         no.dir = inserirArvore(no.dir, elemento);
      } else if (no.elemento > elemento) {
         no.esq = inserirArvore(no.esq, elemento);
      } else {
         System.out.println("Erro de Insercao");
      }
      return no;
   }

   void remover(int elemento) {
      if (elemento == NULO) {
         System.out.println("ERRO!!!!");
         return;
      }

      int i = hashT1(elemento);

      if (t1[i] == elemento) {
         t1[i] = NULO;
      } else if (hashT2(elemento) == 0) {
         if (!removerT3(elemento)) {
            raizArvoreT3 = removerArvore(raizArvoreT3, elemento);
         }
      } else if (hashT2(elemento) == 1) {
         removerLista(elemento);
      } else if (hashT2(elemento) == 2) {
         raizArvoreT2 = removerArvore(raizArvoreT2, elemento);
      } else {
         System.out.println("ERRO!!!!");
      }
   }

   private boolean removerT3(int elemento) {
      int i = hashT3(elemento);
      int ir = rehashT3(elemento);

      if (t3[i] == elemento) {
         t3[i] = NULO;
         if (t3[ir] != NULO) {
            t3[i] = t3[ir];
            t3[ir] = NULO;
         }
         return true;
      } else if (t3[ir] == elemento) {
         t3[ir] = NULO;
         return true;
      }

      return false;
   }

   private void removerLista(int elemento) {
      CelulaDoidona anterior = primeiroListaT2;
      CelulaDoidona atual = primeiroListaT2.prox;

      while (atual != null && atual.elemento != elemento) {
         anterior = atual;
         atual = atual.prox;
      }

      if (atual != null) {
         anterior.prox = atual.prox;

         if (atual == ultimoListaT2) {
            ultimoListaT2 = anterior;
         }

         atual.prox = null;
      }
   }

   private NoDoidona removerArvore(NoDoidona no, int elemento) {
      if (no == null) {
         return null;
      }

      if (elemento < no.elemento) {
         no.esq = removerArvore(no.esq, elemento);
      } else if (elemento > no.elemento) {
         no.dir = removerArvore(no.dir, elemento);
      } else if (no.esq == null) {
         no = no.dir;
      } else if (no.dir == null) {
         no = no.esq;
      } else {
         no.esq = maiorEsq(no, no.esq);
      }

      return no;
   }

   private NoDoidona maiorEsq(NoDoidona i, NoDoidona j) {
      if (j.dir == null) {
         i.elemento = j.elemento;
         j = j.esq;
      } else {
         j.dir = maiorEsq(i, j.dir);
      }
      return j;
   }

   boolean pesquisar(int elemento) {
      boolean resp = false;
      int pos = hashT1(elemento);

      if (elemento == NULO) {
         resp = false;
      } else if (t1[pos] == elemento) {
         resp = true;
      } else {
         pos = hashT2(elemento);
         if (pos == 0) {
            pos = hashT3(elemento);
            if (t3[pos] == elemento) {
               resp = true;
            } else {
               pos = rehashT3(elemento);
               if (t3[pos] == elemento) {
                  resp = true;
               } else {
                  resp = pesquisarArvore(raizArvoreT3, elemento);
               }
            }
         } else if (pos == 1) {
            resp = pesquisarLista(elemento);
         } else {
            resp = pesquisarArvore(raizArvoreT2, elemento);
         }
      }
      return resp;
   }

   private boolean pesquisarLista(int elemento) {
      boolean resp = false;
      for (CelulaDoidona i = primeiroListaT2.prox; i != null; i = i.prox) {
         if (i.elemento == elemento) {
            resp = true;
            i = ultimoListaT2;
         }
      }
      return resp;
   }

   private boolean pesquisarArvore(NoDoidona no, int elemento) {
      boolean resp;

      if (no == null) {
         resp = false;
      } else if (no.elemento < elemento) {
         resp = pesquisarArvore(no.dir, elemento);
      } else if (no.elemento > elemento) {
         resp = pesquisarArvore(no.esq, elemento);
      } else {
         resp = true;
      }
      return resp;
   }

   void mostrar() {
      for (int i = 0; i < TAMT1; i++) {
         if (t1[i] != NULO) {
            System.out.println(t1[i]);
         }
      }

      for (int i = 0; i < TAMT3; i++) {
         if (t3[i] != NULO) {
            System.out.println(t3[i]);
         }
      }

      mostrarLista();
      mostrarArvore(raizArvoreT2);
      mostrarArvore(raizArvoreT3);
   }

   private void mostrarLista() {
      System.out.print("[ ");
      for (CelulaDoidona i = primeiroListaT2.prox; i != null; i = i.prox) {
         System.out.print(i.elemento + " ");
      }
      System.out.println("]");
   }

   private void mostrarArvore(NoDoidona no) {
      System.out.print("[ ");
      mostrarArvoreCentral(no);
      System.out.println("]");
   }

   private void mostrarArvoreCentral(NoDoidona no) {
      if (no != null) {
         mostrarArvoreCentral(no.esq);
         System.out.print(no.elemento + " ");
         mostrarArvoreCentral(no.dir);
      }
   }
}