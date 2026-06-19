package com.ltc.usertestingcicd.mapper;

import com.ltc.usertestingcicd.dtos.UserRequestDto;
import com.ltc.usertestingcicd.dtos.UserResponseDto;
import com.ltc.usertestingcicd.model.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {


    @Mapping(target = "id" , ignore = true)
    UserEntity toEnity (UserRequestDto  userRequestDto);

    UserResponseDto  toDto (UserEntity userEntity);

    @Mapping(target = "id" , ignore = true)
    void updateUser(UserRequestDto userRequestDto,@MappingTarget UserEntity userEntity);
}
