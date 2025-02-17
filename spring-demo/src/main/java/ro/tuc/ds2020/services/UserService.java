package ro.tuc.ds2020.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ro.tuc.ds2020.controllers.handlers.exceptions.model.ResourceNotFoundException;
import ro.tuc.ds2020.dtos.MapInfo;
import ro.tuc.ds2020.dtos.UserDTO;
import ro.tuc.ds2020.dtos.UserDetailsDTO;
import ro.tuc.ds2020.dtos.builders.UserBuilder;
import ro.tuc.ds2020.entities.Userr;
import ro.tuc.ds2020.repositories.UserRepository;

import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



@Service
public class UserService implements UserDetailsService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String URL= "http://DeviceContainer:8080/useridmap/link";
    private final String URL2= "http://DeviceContainer:8080/useridmap";
    @Autowired
    public UserService (UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Autowired
    private RestTemplate restTemplate;

    public List<UserDTO> findUsers() {
        List<Userr> userList = userRepository.findAll();
        return userList.stream()
                .map(UserBuilder::toUserDTO)
                .collect(Collectors.toList());
    }

    public Userr findUserByName2(String name){
        return userRepository.findByName(name);
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Userr user = userRepository.findByName(username);
        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().name());

        return new org.springframework.security.core.userdetails.User(
                user.getName(),
                user.getPassword(),
                Collections.singleton(authority)
        );

    }

    public ResponseEntity<Void> link(MapInfo mapinfo){
        try{
            return restTemplate.postForEntity(URL, mapinfo, Void.class);

        }catch (Exception e){
            LOGGER.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    public ResponseEntity<Void> insertLink(int userId){
        try{
            return restTemplate.postForEntity(URL2, userId, Void.class);

        }catch (Exception e){
            LOGGER.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    public UserDetailsDTO findUserById(int id) {
        Optional<Userr> userOptional = userRepository.findById(id);
        if (!userOptional.isPresent()) {
            LOGGER.error("User with id {} was not found in db", id);
            throw new ResourceNotFoundException(Userr.class.getSimpleName() + " with id: " + id);
        }
        return UserBuilder.toUserDetailsDTO(userOptional.get());
    }

    public int insert(UserDetailsDTO userDTO) {

        Userr user = UserBuilder.toEntity(userDTO);
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user = userRepository.save(user);
        LOGGER.debug("User with id {} was inserted in db", user.getId());
        return user.getId();
    }

    public void update(int id, UserDetailsDTO userDTO) {
        Optional<Userr> userOptional = userRepository.findById(id);
        if (!userOptional.isPresent()) {
            LOGGER.error("User with id {} was not found in db", id);
            throw new ResourceNotFoundException(Userr.class.getSimpleName() + " with id: " + id);
        }

        Userr userToUpdate = userOptional.get();
        userToUpdate.setName(userDTO.getName());
        String encodedPassword = passwordEncoder.encode(userDTO.getPassword());
        userToUpdate.setPassword(encodedPassword);
        userToUpdate.setRole(userDTO.getRole());


        userRepository.save(userToUpdate);
        LOGGER.debug("User with id {} was updated in db", id);
    }

    public void delete(int id) {
        if (!userRepository.existsById(id)) {
            LOGGER.error("User with id {} does not exist in db", id);
            throw new ResourceNotFoundException(Userr.class.getSimpleName() + " with id: " + id);
        }

        userRepository.deleteById(id);
        LOGGER.debug("User with id {} was deleted from db", id);
    }
}
