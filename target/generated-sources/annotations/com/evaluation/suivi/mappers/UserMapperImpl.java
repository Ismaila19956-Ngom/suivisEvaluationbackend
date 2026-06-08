package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.UserEntity;
import com.evaluation.suivi.models.UserDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T00:21:47+0000",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8.0.8 (Alibaba)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Autowired
    private AgentMapper agentMapper;
    @Autowired
    private ProfileMapper profileMapper;

    @Override
    public UserDTO toDto(UserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserDTO.UserDTOBuilder userDTO = UserDTO.builder();

        userDTO.id( entity.getId() );
        userDTO.login( entity.getLogin() );
        userDTO.status( entity.getStatus() );
        userDTO.agent( agentMapper.toDto( entity.getAgent() ) );
        userDTO.profile( profileMapper.toDto( entity.getProfile() ) );

        return userDTO.build();
    }

    @Override
    public UserEntity toEntity(UserDTO dto) {
        if ( dto == null ) {
            return null;
        }

        UserEntity.UserEntityBuilder userEntity = UserEntity.builder();

        userEntity.id( dto.getId() );
        userEntity.login( dto.getLogin() );
        userEntity.status( dto.getStatus() );
        userEntity.agent( agentMapper.toEntity( dto.getAgent() ) );
        userEntity.profile( profileMapper.toEntity( dto.getProfile() ) );

        return userEntity.build();
    }

    @Override
    public List<UserDTO> toDtoList(List<UserEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<UserDTO> list = new ArrayList<UserDTO>( entities.size() );
        for ( UserEntity userEntity : entities ) {
            list.add( toDto( userEntity ) );
        }

        return list;
    }
}
