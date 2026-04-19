@Entity
@Table(name = "pelicula_genero")
@Getter @Setter @NoArgsConstructor
public class PeliculaGenero {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pelicula_id")
    private Pelicula pelicula;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "genero_id")
    private Genero genero;
}