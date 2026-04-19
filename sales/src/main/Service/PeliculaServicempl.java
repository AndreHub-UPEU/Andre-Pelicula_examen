@Service
@RequiredArgsConstructor
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final DirectorRepository directorRepository;
    private final GeneroRepository generoRepository;
    private final PeliculaGeneroRepository pgRepository;
    private final PeliculaMapper peliculaMapper;

    @Override
    @Transactional // Requisito Imagen V
    public PeliculaResponseDTO guardarConGeneros(PeliculaRequestDTO dto) {

        // Uso de orElseThrow() obligatorio
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new EntityNotFoundException("Director no encontrado"));

        Pelicula pelicula = peliculaMapper.toEntity(dto);
        pelicula.setDirector(director);
        Pelicula guardada = peliculaRepository.save(pelicula);

        List<String> nombresGeneros = new ArrayList<>();

        for (UUID generoId : dto.getGeneroIds()) {
            Genero genero = generoRepository.findById(generoId)
                    .orElseThrow(() -> new EntityNotFoundException("Género no encontrado: " + generoId));

            PeliculaGenero pg = new PeliculaGenero();
            pg.setPelicula(guardada);
            pg.setGenero(genero);
            pgRepository.save(pg);

            nombresGeneros.add(genero.getNombre());
        }

        PeliculaResponseDTO response = peliculaMapper.toResponseDto(guardada);
        response.setNombresGeneros(nombresGeneros);
        return response;
    }
}
