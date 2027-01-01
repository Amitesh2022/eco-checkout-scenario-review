package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Reception staffed basket","Retail test reviewer west","Staffed checkout","Queued","ECO-17",LocalDate.now().plusDays(2),"One approved basket outcome was confirmed.",1,3));
  repo.insert("2",new DeskRecord.Input("Workshop self-service mix","Retail test reviewer desk","Self-service","Checking","ECO-18",LocalDate.now().plusDays(6),"Two of four mixed basket outcomes matched.",2,4));
  repo.insert("3",new DeskRecord.Input("Warehouse online returns","Retail test reviewer north","Online basket","Recorded","ECO-19",LocalDate.now().plusDays(10),"All three sample return outcomes matched.",3,3));
  repo.insert("4",new DeskRecord.Input("Archive till case review","Retail test reviewer west","Staffed checkout","Queued","ECO-21",LocalDate.now().plusDays(14),"One test still needs a second run.",1,2));
  repo.insert("5",new DeskRecord.Input("Utilities kiosk test","Retail test reviewer desk","Self-service","Checking","ECO-22",LocalDate.now().plusDays(18),"Two kiosk tests matched and one was pending.",2,3));
  repo.insert("6",new DeskRecord.Input("North online basket check","Retail test reviewer north","Online basket","Recorded","ECO-23",LocalDate.now().plusDays(22),"All four online basket outcomes matched.",4,4));
  }};
 }
}
