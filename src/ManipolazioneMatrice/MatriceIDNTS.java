package ManipolazioneMatrice;

public class MatriceIDNTS extends MatriceID {

    public MatriceIDNTS(int[][] matrix) {
        super(matrix);

    }

    @Override
    public void decrementaRiga(int riga) {
        //System.out.println("Qui con "+riga+"   "+matrix.length);
        if (riga > matrix.length) {
            System.out.println(riga+"   "+matrix.length);
            throw new IllegalArgumentException("Indice riga > della lunghezza ");
        }
        for (int i = 0; i < super.numColonne(); i++) {
            matrix[riga][i]--;
        }
    }

    @Override
    public void incrementaColonna(int colonna) {
        if (colonna > matrix[0].length) {
            //supposizione di matrice rettangolare
            throw new IllegalArgumentException("Indice colonna maggiore delle dimensioni");
        }
        for (int i = 0; i < super.numRighe(); i++) {
            matrix[i][colonna]++;
        }
    }
}
