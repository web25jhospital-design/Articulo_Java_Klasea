
import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        Author autorea = new Author ("aitzol");
        LocalDate gaur =  LocalDate.now();
        Articulo a1 = new Articulo("Lehen java artikulua", autorea, gaur, Categoria.BACKEND);
        System.out.println(a1.toString());
    }
}
