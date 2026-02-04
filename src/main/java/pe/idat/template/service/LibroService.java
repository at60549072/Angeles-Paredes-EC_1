package pe.idat.template.service;

import org.springframework.stereotype.Service;

import pe.idat.template.dto.LibroDTO;
import pe.idat.template.entity.Libro;
import pe.idat.template.repository.LibroRepository;

import java.util.List;

@Service
public class LibroService {
	private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> listar() {
        return libroRepository.findAll();
    }

    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    public Libro guardar(LibroDTO dto) {
        Libro libro = new Libro();
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setIsbn(dto.getIsbn());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
        libro.setStock(dto.getStock());
        libro.setPrecio(dto.getPrecio());

        return libroRepository.save(libro);
    }

    public Libro actualizar(Long id, LibroDTO dto) {
        Libro libro = obtenerPorId(id);
        if (libro == null) return null;

        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setIsbn(dto.getIsbn());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
        libro.setStock(dto.getStock());
        libro.setPrecio(dto.getPrecio());

        return libroRepository.save(libro);
    }

    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }
    
    public List<Libro> buscarPorAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }

    public Libro buscarPorIsbn(String isbn) {
        return libroRepository.findByIsbn(isbn).orElse(null);
    }
}
