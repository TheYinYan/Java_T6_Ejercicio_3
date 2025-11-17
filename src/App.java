public class App {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 3; i++) {
            int palo = (int) (Math.random() * 4 + 1);
            String stringPalo = "";
            switch (palo) {
                case 1 -> stringPalo = "oros";
                case 2 -> stringPalo = "copas";
                case 3 -> stringPalo = "espadas";
                case 4 -> stringPalo = "bastos";
            }
            int valor = (int) (Math.random() * 10 + 1);
            String stringValor = "";
            switch (valor) {
                case 1 -> stringValor = "As";
                case 2 -> stringValor = "2";
                case 3 -> stringValor = "3";
                case 4 -> stringValor = "4";
                case 5 -> stringValor = "5";
                case 6 -> stringValor = "6";
                case 7 -> stringValor = "7";
                case 8 -> stringValor = "Sota";
                case 9 -> stringValor = "Caballo";
                case 10 -> stringValor = "Rey";
            }
            System.out.printf("%s de %s%n", stringValor, stringPalo);
        }
    }
}
