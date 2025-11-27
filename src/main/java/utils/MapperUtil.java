package utils;

import org.springframework.stereotype.Component;
import org.modelmapper.ModelMapper;


@Component
public class MapperUtil {

    private final ModelMapper modelMapper;

    public MapperUtil() {
        this.modelMapper = new ModelMapper();
    }

    public <D, T> D convertToEntity(T dto, Class<D> entityClass) {
        return modelMapper.map(dto, entityClass);
    }

    public <D, T> D convertToDTO(T entity, Class<D> dtoClass) {
        return modelMapper.map(entity, dtoClass);
    }
}

