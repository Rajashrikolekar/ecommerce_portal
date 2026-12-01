package com.app.ecom.service;

import com.app.ecom.dto.AddressDTO;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> fetchAllUsers() {
       return userRepository.findAll().stream()
               .map(this::mapToUserResponse)
               .collect(Collectors.toList());
    }

    public void addUser(UserRequest userRequest) {
        User user=new User();
        updateUserFromRequest(user,userRequest);
        userRepository.save(user);
    }

    public UserResponse fetchUser(Long id) {
        return userRepository.findById(id)
                .map(this::mapToUserResponse).get();
    }
    public boolean updateUser(UserRequest updatedUserRequest, Long id) {
        return userRepository.findById(id)
                .map(existingUser -> {
                   updateUserFromRequest(existingUser,updatedUserRequest);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }

    private UserResponse mapToUserResponse(User user){
        UserResponse response=new UserResponse();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
       if(user.getAddress()!=null){
           AddressDTO addressDTO=new AddressDTO();
           addressDTO.setCity(user.getAddress().getCity());
           addressDTO.setZipcode(user.getAddress().getZipcode());
           addressDTO.setCountry(user.getAddress().getCountry());
           addressDTO.setStreet(user.getAddress().getStreet());
           addressDTO.setState(user.getAddress().getState());
           response.setAddress(addressDTO);
       }
       return response;
    }
    private void updateUserFromRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        if(userRequest.getAddress()!=null){
            Address address=new Address();
            address.setCity(userRequest.getAddress().getCity());
            address.setZipcode(userRequest.getAddress().getZipcode());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setStreet(userRequest.getAddress().getStreet());
            address.setState(userRequest.getAddress().getState());
            user.setAddress(address);
        }
    }
}
