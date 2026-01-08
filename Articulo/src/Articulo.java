import java.time.LocalDate;
public class Articulo {
    private String titulo;
    private Author autor;
    private LocalDate fechaPublicacion;
    private Categoria categoria;
    
    public Articulo(String titulo, Author autor, LocalDate fechaPublicacion, Categoria categoria) {
        this.titulo = titulo;
        this.autor = autor;
        this.fechaPublicacion = fechaPublicacion;
        this.categoria = categoria;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public Author getAutor() {
        return autor;
    }
    public void setAutor(Author autor) {
        this.autor = autor;
    }
    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }
    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }
    public Categoria getCategoria() {
        return categoria;
    }
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Articulo{");
        sb.append("titulo=").append(titulo);
        sb.append(", autor=").append(autor.getName());
        sb.append(", fechaPublicacion=").append(fechaPublicacion);
        sb.append(", categoria=").append(categoria);
        sb.append('}');
        return sb.toString();
    }

}
