import Binaria.ArvoreBinaria;
import AVL.ArvoreAVL;

class DoidonaComTADsProntas {
   final int TAMT1 = 100;
   final int TAMT3 = 100;
   final int NULO = -0x7FFFFF;

   int[] t1;
   int[] t3;

   ArvoreBinaria arvoreBinaria;
   ListaEncadeada lista;
   ArvoreAVL arvoreAVL;

   public DoidonaComTADsProntas(){
      t1 = new int [TAMT1];
      t3 = new int [TAMT3];

      for(int i = 0; i < TAMT1; i++){
         t1[i] = NULO;
      }
      for(int i = 0; i < TAMT3; i++){
         t3[i] = NULO;
      }

      arvoreBinaria = new ArvoreBinaria();
      arvoreAVL = new ArvoreAVL();
      lista = new ListaEncadeada();
   }

   public int hashT1(int elemento){
      return Math.floorMod(elemento, TAMT1);
   }

   public int hashT2(int elemento){
      return Math.floorMod(elemento, 3);
   }

   public int hashT3(int elemento){
      return Math.floorMod(elemento, TAMT3);
   }

   public int rehashT3(int elemento){
      return (hashT3(elemento) + 1) % TAMT3;
   }

   public void inserir(int elemento){
      if (elemento == NULO) {
         System.out.println("ERRO!!!!");
         return;
      }

      if (pesquisar(elemento)) {
         System.out.println("ERRO!!!!");
         return;
      }

      int i = hashT1(elemento);
      if(t1[i] == NULO){
         t1[i] = elemento;
      }else if(hashT2(elemento) == 0){
         i = hashT3(elemento);
         if(t3[i] == NULO){
            t3[i] = elemento;
         } else {
            i = rehashT3(elemento);
            if(t3[i] == NULO){
               t3[i] = elemento;
            } else {
               try {
                  arvoreBinaria.inserir(elemento);
               } catch (Exception e) {
                  System.out.println("ERRO!!!!");
               }
            }
         }
      }else if (hashT2(elemento) == 1){
         lista.inserirFim(elemento);
      }else if (hashT2(elemento) == 2){
         try {
            arvoreAVL.inserir(elemento);
         } catch (Exception e) {
            System.out.println("ERRO!!!!");
         }
      } else {
         System.out.println("ERRO!!!!");
      }
   }

   void remover (int elemento){
      if (elemento == NULO) {
         System.out.println("ERRO!!!!");
         return;
      }

      int pos = hashT1(elemento);
      if (t1[pos] == elemento) {
         t1[pos] = NULO;
         return;
      }

      if (hashT2(elemento) == 0) {
         if (removerT3(elemento) == false) {
            try {
               arvoreBinaria.remover(elemento);
            } catch (Exception e) {
               System.out.println("ERRO!!!!");
            }
         }
      } else if (hashT2(elemento) == 1) {
         try {
            lista.removerElemento(elemento);
         } catch (Exception e) {
            System.out.println("ERRO!!!!");
         }
      } else if (hashT2(elemento) == 2) {
         try {
            arvoreAVL.remover(elemento);
         } catch (Exception e) {
            System.out.println("ERRO!!!!");
         }
      } else {
         System.out.println("ERRO!!!!");
      }
   }

   private boolean removerT3(int elemento) {
      int pos = hashT3(elemento);
      int posRehash = rehashT3(elemento);

      if (t3[pos] == elemento) {
         t3[pos] = NULO;
         if (t3[posRehash] != NULO) {
            t3[pos] = t3[posRehash];
            t3[posRehash] = NULO;
         }
         return true;
      } else if (t3[posRehash] == elemento) {
         t3[posRehash] = NULO;
         return true;
      }

      return false;
   }

   boolean pesquisar (int elemento){
      boolean resp = false;
      int pos = hashT1(elemento);
      if(elemento == NULO){
         resp = false;
      } else if(t1[pos] == elemento){
         resp = true;
      }else {
         pos = hashT2(elemento);
         if (pos == 0){
            pos = hashT3(elemento);
            if(t3[pos] == elemento){
               resp = true;
            }else{
               pos = rehashT3(elemento);
               if(t3[pos] == elemento){
                  resp = true;
               }else{
                  resp = arvoreBinaria.pesquisar(elemento);
               }
            }
         }else if (pos == 1){
            resp = lista.pesquisar(elemento);
         } else {
            resp = arvoreAVL.pesquisar(elemento);
         }
      }
      return resp;
   }

   void mostrar(){
      //t1, t3, arvoreBinaria, lista, arvoreAVL
      for(int i = 0; i < TAMT1; i++){
         if(t1[i] != NULO){
            System.out.println(t1[i]);
         }
      }
      for(int i = 0; i < TAMT3; i++){
         if(t3[i] != NULO){
            System.out.println(t3[i]);
         }
      }
      arvoreBinaria.mostrar();
      lista.mostrar();
      arvoreAVL.mostrar();
   }
}