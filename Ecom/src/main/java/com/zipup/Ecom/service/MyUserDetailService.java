package com.zipup.Ecom.service;

import com.zipup.Ecom.model.User;
import com.zipup.Ecom.model.UserPrinciples;
import com.zipup.Ecom.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
    private Userrepo repo;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user=repo.findByName(username);
        if(user==null){
            System.out.println(("success"));
            throw new  UsernameNotFoundException("user not fouind");
        }

        return new UserPrinciples(user);
    }
}
