package sprint2.BestGymEver;

import java.nio.file.*;
import java.util.*;
import java.io.*;
import java.time.*;

public class Gym {

    List<Member> memberList = new ArrayList<>();


    public void loadMemberFile(String file) {//Jag kan inte lämna parantesen tom men den används inte
        try (BufferedReader br = new BufferedReader(new FileReader("src/sprint2/BestGymEver/Memberfile.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 7) continue;
                if (parts[0].equalsIgnoreCase("Namn")) continue; // för att hoppa över första raden med titlar

                String name = parts[0].trim();
                String address = parts[1].trim();
                String email = parts[2].trim();
                String ssn = parts[3].trim();
                LocalDate firstPaymentDate = LocalDate.parse(parts[4].trim());
                LocalDate lastPaymentDate = LocalDate.parse(parts[5].trim());
                String memberLevel = parts[6].trim();

                Member m = new Member(name, address, email, ssn, firstPaymentDate, lastPaymentDate, memberLevel);
                memberList.add(m);
            }
        } catch (Exception e) {
            //System.out.println("Error reading file");
            e.printStackTrace();
        }

        System.out.println("Antal medlemmar: " + memberList.size());
        System.out.println(memberList.get(0).name);
        System.out.println(memberList.get(0).firstPaymentDate);
    }

    public Member findName(String member) {
        for (Member m : memberList) {
            if (m.name.equalsIgnoreCase(member)) return m;
        }
        return null;
    }

    public Member findSsn(String member) {
        for (Member m : memberList) {
            if (m.ssn.equalsIgnoreCase(member)) return m;
        }
        return null;
    }

    public Member find(String question) {
        question = question.trim();
        int digits = 0;
        for (char c : question.toCharArray()) {
            if (Character.isDigit(c)) digits++;
        }

        if (digits >= 10) {
            return findSsn(question);
        } else {
            return findName(question);
        }
    }

    boolean isPayingMember(Member m) {
        return !m.lastPaymentDate.isBefore(LocalDate.now().minusYears(1));
    }

    public void printOut(Member m) {
        if (m == null) {
            System.out.println("Obehörig - Ej registrerad medlem.");
        } else if (isPayingMember(m)) {
            System.out.println("Kunden är medlem");
        } else {
            System.out.println("Föredetta medlem");
        }
    }

    public void logVisit(Member m) throws IOException {
        String line = m.name + ";" + m.ssn + ";" + LocalDate.now() + System.lineSeparator(); // lineseparator för säkra rader
        Files.writeString(Path.of("src/sprint2/BestGymEver/PtFile.txt"), line, StandardOpenOption.APPEND); // StandardOpenOption.CREATE Funkade inte, fråga Sigrun!
        System.out.println("Besöket loggades för " + m.name);
    }


    public void loadPtFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("src/sprint2/BestGymEver/PtFile.txt"))) {
            System.out.println("\nPT-logg: ");
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 3) continue;
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Ingen logg hittades.");
        }


    }
}


