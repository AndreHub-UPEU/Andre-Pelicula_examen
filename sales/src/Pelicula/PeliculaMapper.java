@Mapper(componentModel = "spring")
public interface PeliculaMapper {
    @Mapping(target = "director", ignore = true)
    Pelicula toEntity(PeliculaRequestDTO dto);

    @Mapping(target = "nombreDirector", source = "director.nombre")
    @Mapping(target = "nombresGeneros", ignore = true) // Se llena manualmente en el Service
    PeliculaResponseDTO toResponseDto(Pelicula pelicula);
}