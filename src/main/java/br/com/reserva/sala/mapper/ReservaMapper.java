package br.com.reserva.sala.mapper;

import br.com.reserva.sala.domain.dto.ReservaRequestDTO;
import br.com.reserva.sala.domain.dto.ReservaResponseDTO;
import br.com.reserva.sala.domain.entity.ReservaEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ReservaMapper {

    @Autowired
    private ModelMapper modelMapper;

    // DTO → Entity
    public ReservaEntity toEntity(ReservaRequestDTO dto) {
        return modelMapper.map(dto, ReservaEntity.class);
    }

    // Entity → ResponseDTO
    public ReservaResponseDTO toResponseDTO(ReservaEntity entity) {
        return modelMapper.map(entity, ReservaResponseDTO.class);
    }

    // Lista Entity → Lista ResponseDTO
    public List<ReservaResponseDTO> toResponseDTOList(List<ReservaEntity> entities) {
        return entities.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}