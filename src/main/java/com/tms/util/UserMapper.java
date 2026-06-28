package com.tms.util;

import com.tms.model.User;
import com.tms.model.dto.TripResponseDto;
import com.tms.model.dto.UserResponseDto;
import com.tms.repository.TripRepository;
import com.tms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class UserMapper {
    TripMapper tripMapper = new TripMapper();
    public UserResponseDto mapFromUserToUserResponseDto(User user){
        if(user==null){
            throw new NullPointerException();
        }
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setId(user.getId());
        userResponseDto.setFirstName(user.getFirstName());
        userResponseDto.setLastName(user.getLastName());
        userResponseDto.setBirthDate(user.getBirthDate());
        if(user.getTrips()!=null){
            List<TripResponseDto> trips = user.getTrips().stream()
                    .map(tripMapper::mapFromTripToResponseDto)
                    .toList();
            userResponseDto.setTrips(trips);
        }

        return userResponseDto;
    }


}
