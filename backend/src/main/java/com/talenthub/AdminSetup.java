package com.talenthub;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
@Component public class AdminSetup implements CommandLineRunner {final Accounts users;AdminSetup(Accounts u){users=u;}public void run(String... args){String pw=System.getenv("ADMIN_PASSWORD");if(pw!=null&&pw.length()>=8&&users.findAll().stream().noneMatch(a->a.email.equals("admin@talenthub.local"))){Account a=new Account();a.name="Administrator";a.email="admin@talenthub.local";
a.role="ADMIN";a.password=new BCryptPasswordEncoder().encode(pw);users.save(a);}}}
