package DecrementaRigheIncrementaColonne;

public abstract class ManipolaMatrice<T> extends Thread{
      protected T [][] matrice ;

      public ManipolaMatrice(T[][] matrice) {
            this.matrice = matrice;
      }

      public abstract void decrementaRiga(int index);

      public abstract void incrementaColonna(int index);
}
