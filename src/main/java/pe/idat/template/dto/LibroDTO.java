package pe.idat.template.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class LibroDTO {

    @NotNull
    @Size(max = 200)
    private String titulo;

    @NotNull
    @Size(max = 100)
    private String autor;

    @NotNull
    @Size(min = 13, max = 13)
    private String isbn;

    @NotNull
    @Min(1500)
    private Integer anioPublicacion;

    @NotNull
    @Min(0)
    private Integer stock;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    private Double precio;
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Integer getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(Integer anioPublicacion) { this.anioPublicacion = anioPublicacion; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}
