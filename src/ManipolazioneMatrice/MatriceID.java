package ManipolazioneMatrice;

public abstract class MatriceID {
    /*Questa classe si occupa di determinare le operazioni da effettuare sulla matrice, ossia incrementare e decrementare una riga ed incrementare una colonna*/
    protected int [][] matrix;

    public MatriceID(int[][] matrix) {
        this.matrix = matrix;
    }

    //questi metodi prendono l'indice di riferimento
    public abstract void decrementaRiga(int riga) throws InterruptedException;

    public abstract void incrementaColonna (int colonna) throws InterruptedException;

    public int numRighe(){
        return matrix.length;
    }
    public int numColonne(){
        return matrix[0].length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        for (int i = 0; i < matrix.length; i++) {
            sb.append("[");
            for (int j = 0; j < matrix[i].length; j++) {
                sb.append(matrix[i][j]);
                if(j != matrix[i].length-1)
                    sb.append(", ");
            }
            sb.append("]\n");
        }
        return sb.toString();
    }
}
