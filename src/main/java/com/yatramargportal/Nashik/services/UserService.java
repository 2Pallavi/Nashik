package com.yatramargportal.Nashik.services;

import com.yatramargportal.Nashik.Repositories.UserRepository;
import com.yatramargportal.Nashik.dto.AdminSupplierCreateDto;
import com.yatramargportal.Nashik.dto.SignUpDto;
import com.yatramargportal.Nashik.dto.SupplierSignUpDto;
import com.yatramargportal.Nashik.dto.UserDto;
import com.yatramargportal.Nashik.entity.User;
import com.yatramargportal.Nashik.entity.enums.Role;
import com.yatramargportal.Nashik.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new BadCredentialsException("User with email "+ username +" not found"));
    }

    public User getUserById(Long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with id "+ userId +
                " not found"));
    }

    public User getUsrByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

/*
    public UserDto signUp(SignUpDto signUpDto) {
        Optional<User> user = userRepository.findByEmail(signUpDto.getEmail());
        if(user.isPresent()) {
            throw new BadCredentialsException("User with email already exits "+ signUpDto.getEmail());
        }

        User toBeCreatedUser = modelMapper.map(signUpDto, User.class);
        toBeCreatedUser.setPassword(passwordEncoder.encode(toBeCreatedUser.getPassword()));

        User savedUser = userRepository.save(toBeCreatedUser);
        return modelMapper.map(savedUser, UserDto.class);
    }
*/
public UserDto signUp(SignUpDto signUpDto) {
    Optional<User> user = userRepository.findByEmail(signUpDto.getEmail());

    if(user.isPresent()) {
        throw new BadCredentialsException(
                "User with email already exits " + signUpDto.getEmail()
        );
    }

    User toBeCreatedUser = modelMapper.map(signUpDto, User.class);

    toBeCreatedUser.setPassword(
            passwordEncoder.encode(toBeCreatedUser.getPassword())
    );

    // Default role for every new user
    toBeCreatedUser.setRoles(Set.of(Role.USER));

    User savedUser = userRepository.save(toBeCreatedUser);

    return modelMapper.map(savedUser, UserDto.class);
}
/*
    public UserDto supplierSignUp(SupplierSignUpDto signUpDto) {

        Optional<User> user =
                userRepository.findByEmail(signUpDto.getEmail());

        if (user.isPresent()) {
            throw new BadCredentialsException(
                    "User with email already exists "
                            + signUpDto.getEmail()
            );
        }

        User supplier =
                modelMapper.map(signUpDto, User.class);

        supplier.setPassword(
                passwordEncoder.encode(
                        supplier.getPassword()
                )
        );

        supplier.setRoles(Set.of(Role.SUPPLIER));

        User savedSupplier =
                userRepository.save(supplier);

        return modelMapper.map(
                savedSupplier,
                UserDto.class
        );
    }
*/
    @Transactional
    public UserDto createSupplierByAdmin(AdminSupplierCreateDto dto) {

        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered.");
        }

        User supplier = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .roles(Set.of(Role.SUPPLIER))
                .build();

        User savedUser = userRepository.save(supplier);

        return modelMapper.map(savedUser, UserDto.class);
    }

    public User save(User newUser) {
        return userRepository.save(newUser);
    }



}
