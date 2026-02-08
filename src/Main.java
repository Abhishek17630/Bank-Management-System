import com.ChoudharyBank.AppRunner;
import com.ChoudharyBank.handler.AccountHandler;
import com.ChoudharyBank.handler.CustomerHandler;
import com.ChoudharyBank.repo.*;
import com.ChoudharyBank.repo.impl.csv.*;
import com.ChoudharyBank.service.*;
import com.ChoudharyBank.service.impl.*;

import java.nio.file.Path;
import java.nio.file.Paths;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // use workspace-relative `data` directory so the app works when cloned/run elsewhere
        Path dataDir = Paths.get("data");

        CustomerRepository customerRepository = new CustomerCsvRepositoryImpl(dataDir.resolve("customers.csv"));
        CustomerService customerService = new CustomerServiceImpl(customerRepository);
        CustomerHandler customerHandler = new CustomerHandler(customerService);


        TransactionRepository transactionRepository = new TransactionCsvRepositoryImpl(dataDir.resolve("transaction.csv"));
        TransactionService transactionService = new TransactionServiceImpl(transactionRepository);

        AccountRepository accountRepository = new AccountCsvRepositoryImpl(dataDir.resolve("accounts.csv"));
        AccountService accountService = new AccountServiceImpl(accountRepository, transactionService);
        AccountHandler accountHandler = new AccountHandler(accountService, customerService);

        AppRunner app = new AppRunner(customerHandler, accountHandler, transactionService);
        app.run();
    }
}