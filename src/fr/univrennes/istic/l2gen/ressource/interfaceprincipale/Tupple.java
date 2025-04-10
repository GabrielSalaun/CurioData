package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale;

// Classe inutilisée dans le projet pour le moment
// mais qui peut être utile pour la suite
public class Tupple<K extends Comparable<K>, V extends Comparable<V>> implements Comparable<Tupple<K, V>> {
    private K x;
    private V y;

    public Tupple(K x, V y) {
        this.x = x;
        this.y = y;
    }

    public K getX() {
        return x;
    }

    public void setX(K x) {
        this.x = x;
    }

    public V getY() {
        return y;
    }

    public void setY(V y) {
        this.y = y;
    }

    @Override
    public int compareTo(Tupple<K, V> o) {
        if (x.compareTo(o.getX()) == 0) {
            return y.compareTo(o.getY());
        } else {
            return x.compareTo(o.getX());
        }
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

}