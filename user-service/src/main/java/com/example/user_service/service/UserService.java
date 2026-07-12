package com.example.user_service.service;

import com.example.user_service.dto.AddressDTO;
import com.example.user_service.dto.LoginDTO;
import com.example.user_service.dto.UserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.exceptions.InvalidCredentialsException;
import com.example.user_service.model.Address;
import com.example.user_service.model.User;
import com.example.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
//import com.ecommerce.user.dto.AddressDTO;
//import com.ecommerce.user.dto.UserRequest;
//import com.ecommerce.user.dto.UserResponse;
//import com.ecommerce.user.model.Address;
//import com.ecommerce.user.model.User;
//import com.ecommerce.user.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
//    List<User> users = new ArrayList<>();
//    private int nextId = 1;
    private final UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public List<UserResponse> fetchAllUsers(){
        logger.info("Fetching all users from repository");
        List<UserResponse> users = userRepository.findAll().stream().map(this::mapUserToUserResponse).collect(Collectors.toList());
        logger.info("Fetched {} users from repository", users.size());
        return users;
    }

    public Optional<UserResponse> getUserById(String id){
        logger.info("Fetching user by id={}", id);
        Optional<UserResponse> opt =  userRepository.findById(id).map(this::mapUserToUserResponse);
        if (opt.isPresent()) {
            logger.info("Fetched user successfully for id={}", id);
        } else {
            logger.warn("User not found for id={}", id);
        }
        return opt;
    }


    public void addUser(UserRequest userRequest){
        logger.info("Persisting user for email={}", userRequest.getEmail());
        User savedUser = userRepository.save(mapUserRequestToUser(userRequest));
        logger.info("User persisted successfully with id={}, email={}", savedUser.getId(), savedUser.getEmail());
    }

    public UserResponse mapUserToUserResponse(User user){
        logger.debug("Mapping User entity to UserResponse for id={}", user.getId());
        UserResponse userResponse = new UserResponse();
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setFirstname(user.getFirstname());
        userResponse.setLastname(user.getLastname());
        if(user.getAddress()!=null){
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZip(user.getAddress().getZip());
            userResponse.setAddress(addressDTO);
        }
        logger.debug("Mapped UserResponse for id={}", user.getId());
        return userResponse;
    }

    public User mapUserRequestToUser(UserRequest userRequest){
        logger.debug("Mapping UserRequest to User entity for email={}", userRequest.getEmail());
        User user = new User();
        user.setFirstname(userRequest.getFirstName());
        user.setLastname(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        if(userRequest.getAddress()!=null){
//            Address addressDTO = new AddressDTO();
//            addressDTO.setStreet(userRequest.getAddress().getStreet());
//            addressDTO.setCity(userRequest.getAddress().getCity());
//            addressDTO.setCountry(userRequest.getAddress().getCountry());
//            addressDTO.setZip(userRequest.getAddress().getZip());
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setZip(userRequest.getAddress().getZip());
            address.setState(userRequest.getAddress().getState());
            user.setAddress(address);
            logger.debug("Mapped address for email={}", userRequest.getEmail());
        }
        return user;
    }

//    here we have created a user
//    public UserResponse loginUser(LoginDTO loginDTO) {
//        Optional<User> optUser = Optional.of(userRepository.findByEmailOrPhone(loginDTO.getUserID(),
//                loginDTO.getUserID()).orElseThrow(() -> new InvalidCredentialsException("Invalid credentials userid or password")));
//        if (optUser.isPresent()) {
//            User user = optUser.get();
//            if (passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
//                return mapUserToUserResponse(user);
//            }
//        }
//        return mapUserToUserResponse(optUser.get());
//    }

///   Here i will create an update function to update User details in Database
    public UserResponse loginUser(LoginDTO loginDTO) {
        User user = userRepository.findByEmailOrPhone(loginDTO.getUserID() , loginDTO.getUserID())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid credentials"));

        boolean passwordMatches = passwordEncoder.matches(
                loginDTO.getPassword(),
                user.getPassword()
        );

        if (!passwordMatches) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return mapUserToUserResponse(user);
    }

}
