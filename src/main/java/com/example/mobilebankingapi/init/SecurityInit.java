package com.example.mobilebankingapi.init;

import com.example.mobilebankingapi.domain.Role;
import com.example.mobilebankingapi.domain.User;
import com.example.mobilebankingapi.repository.RoleRepository;
import com.example.mobilebankingapi.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SecurityInit {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
       void init() {
           Role admin = new Role();
           admin.setRole("ADMIN");
           Role staff = new Role();
           staff.setRole("STAFF");
           Role customer = new Role();
           customer.setRole("CUSTOMER");
           Role defaultRole = new Role();
           defaultRole.setRole("USER");

           if(roleRepository.count() == 0) {
               roleRepository.saveAll(List.of(admin, staff, customer, defaultRole));
           }
           if(userRepository.count() == 0) {
               User userAdmin = new User();
               userAdmin.setUsername("admin");
               userAdmin.setPassword(passwordEncoder.encode("qwer@1234"));
               userAdmin.setIsEnabled(true);
               userAdmin.setRoles(List.of(defaultRole,admin));

               User userStaff = new User();
               userStaff.setUsername("staff");
               userStaff.setPassword(passwordEncoder.encode("qwer@1234"));
               userStaff.setIsEnabled(true);
               userStaff.setRoles(List.of(defaultRole,staff));

               User userCustomer = new User();
               userCustomer.setUsername("customer");
               userCustomer.setPassword(passwordEncoder.encode("qwer@1234"));
               userCustomer.setIsEnabled(true);
               userCustomer.setRoles(List.of(defaultRole,customer));

               userRepository.saveAll(List.of(userAdmin, userStaff, userCustomer));
           }
       }

}
