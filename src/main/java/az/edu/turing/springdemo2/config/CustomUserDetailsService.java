//package az.edu.turing.springdemo2.config;
//
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
//
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//
//        UserDetails build1 = User.withUsername("admin")
//                .password("admin") // Use a password encoder in production
//                .roles("ADMIN")
//                .build();
//        UserDetails build = User.withUsername("user")
//                .password("user")
//                .roles("USER")
//                .build();
//         new InMemoryUserDetailsManager(build1, build);
//         return
//
//    }
//}