public class Contador {
    private int count;

    public Contador() {
        count = 0;
    }

    public void incrementar() {
        count++;
    }

    public void decrementar() throws Exception {
        if (count == 0) {
            throw new Exception("Contador não pode ser negativo");
        }
        count--;
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) {
        Contador c = new Contador();

        try {
            c.incrementar();
            c.incrementar();
            System.out.println("Valor atual: " + c.getCount());
            c.decrementar();
            System.out.println("Valor após decrementar: " + c.getCount());
            c.decrementar();
            c.decrementar(); // Vai lançar exceção
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}