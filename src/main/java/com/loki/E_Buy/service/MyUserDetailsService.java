package com.loki.E_Buy.service;

import com.loki.E_Buy.model.User;
import com.loki.E_Buy.model.UserPrincipal;
import com.loki.E_Buy.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user =  userRepo.findByUsername(username);
       if(user==null){
           throw new UsernameNotFoundException("User not Found");
       }

        return new UserPrincipal(user);
    }
}
