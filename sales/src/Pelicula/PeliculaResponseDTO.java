@Data
public class PeliculaResponseDTO {
    private UUID id;
    private String titulo;
    private String sinopsis;
    private Integer anyoEstreno;
    private Integer duracionMinutos;
    private String clasificacion;
    private String nombreDirector; // Requerido
    private List<String> nombresGeneros; // Requerido
}