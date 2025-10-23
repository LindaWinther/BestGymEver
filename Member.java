package sprint2.BestGymEver;

import java.time.LocalDate;

public class Member {
    String name;
    String address;
    String email;
    String ssn;
    LocalDate firstPaymentDate;
    LocalDate lastPaymentDate;
    String memberLevel;

    public Member(String name, String address, String email, String ssn,
                  LocalDate firstPaymentDate, LocalDate lastPaymentDate, String memberLevel) {

        this.name = name;
        this.address = address;
        this.email = email;
        this.ssn = ssn;
        this.firstPaymentDate = firstPaymentDate;
        this.lastPaymentDate = lastPaymentDate;
        this.memberLevel = memberLevel;
    }
}

