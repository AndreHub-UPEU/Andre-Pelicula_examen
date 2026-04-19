@Entity
@Table(name = "peliculas")
@Getter @Setter @NoArgsConstructor
public class Pelicula {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(length = 1000)
    private String sinopsis;

    @Column(nullable = false)
    private Integer anyoEstreno;

    @Column(nullable = false)
    private Integer duracionMinutos;

    @Column(length = 10)
    private String clasificacion;

    // Relación obligatoria según imagen III
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "director_id")
    private Director director;

    // Relación con tabla intermedia manual
    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PeliculaGenero> generos = new ArrayList<>();
}
