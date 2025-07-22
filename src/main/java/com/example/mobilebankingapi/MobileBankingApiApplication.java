package com.example.mobilebankingapi;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.dto.CreateAccountRequest;
import com.example.mobilebankingapi.dto.CreateCustomerRequest;
import com.example.mobilebankingapi.repository.AccountRepository;
import com.example.mobilebankingapi.repository.AccountTypeRepository;
import com.example.mobilebankingapi.repository.CustomerRepository;
import com.example.mobilebankingapi.service.impl.CustomerServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class MobileBankingApiApplication implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final AccountTypeRepository accountTypeRepository;
    private final AccountRepository accountRepository;


    public static void main(String[] args) {
        SpringApplication.run(MobileBankingApiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        Customer customer = new Customer();
//        customer.setGender("Male");
//        customer.setRemark("This is a remark");
//        customer.setFullName("John Doe");
//        customer.setEmail("john@gmail.com");
//        customer.setPhone("0963421334");
//        customer.setNationalId("82473657943");
//        customer.setIsDeleted(false);
//
//        AccountType accountType = new AccountType();
//        accountType.setType("Mobile Saving");
//        accountTypeRepository.save(accountType);
//        customerRepository.save(customer);
    }
}
