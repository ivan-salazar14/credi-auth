package co.com.crediauth.r2dbc.helper;

import io.r2dbc.spi.Row;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Utility class for object mapping operations.
 * Provides methods to map between different object types.
 */
@Component
public class MapperUtil {

    private final ModelMapper modelMapper;

    public MapperUtil() {
        this.modelMapper = new ModelMapper();
        this.modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true);
    }

    /**
     * Maps the source object to the specified destination type.
     *
     * @param <D> the type of the destination object
     * @param source the source object to map from
     * @param destinationType the destination type to map to
     * @return a new instance of the destination type with values mapped from the source
     */
    public <D> D map(Object source, Class<D> destinationType) {
        if (source == null) {
            return null;
        }
        return modelMapper.map(source, destinationType);
    }

    /**
     * Maps a list of source objects to a list of the specified destination type.
     *
     * @param <D> the type of the destination objects
     * @param sourceList the list of source objects to map from
     * @param destinationType the destination type to map to
     * @return a list of the destination type with values mapped from the source list
     */
    public <D> List<D> mapList(List<?> sourceList, Class<D> destinationType) {
        if (sourceList == null) {
            return null;
        }
        return sourceList.stream()
                .map(source -> map(source, destinationType))
                .collect(Collectors.toList());
    }

    /**
     * Creates a function that maps a row to the specified type.
     *
     * @param <T> the target type
     * @param clazz the target class
     * @return a function that maps a row to the specified type
     */
    public <T> Function<Row, T> getRowMapper(Class<T> clazz) {
        return row -> map(row, clazz);
    }
}
