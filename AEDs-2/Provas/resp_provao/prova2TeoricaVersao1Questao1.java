import java.util.*;

public class prova2TeoricaVersao1Questao1 {
    private boolean isEspelho(No a, No b) {
        // 1. Caso base: ambas as subárvores são nulas
        if (a == null && b == null) {
            return true;
        }
        
        // 2. Se apenas uma for nula (e a outra não), não são espelhadas
        if (a == null || b == null) {
            return false;
        }
        
        // 3. Verifica se o elemento atual bate E se as subárvores cruzadas são espelhadas
        return (a.elemento == b.elemento) && 
            isEspelho(a.esq, b.dir) && 
            isEspelho(a.dir, b.esq);
    }
}