package com.store.system;

import com.store.phones.Phone;

import java.util.ArrayList;
import java.util.List;

public class PhoneStroreManagement {
    private List<Phone> phones;
    public PhoneStroreManagement(){
        phones = new ArrayList<>();
    }

    public void addPhone() {
        Phone phone = new Phone();
        phone.inputDetails();
        phones.add(phone);
        phone.calculateTotalPrice();
        System.out.println("Add new phone successfully");
    }

    public void showAllPhone() {
        if (phones.isEmpty()) {
            System.out.println("No phone");
            return;
        }
        for (Phone phone : phones) {
            phone.displayDetails();
            phone.calculateTotalPrice();
            System.out.println();
        }
    }

    public void findMostExpensive() {
        if (phones.isEmpty()) {
            System.out.println("No phone");
            return;
        }
        Phone mostExpensive = phones.get(0);
        for (Phone phone : phones) {
            if (phone.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = phone;
            }
        }
        System.out.println("Most expensive phone:");
        mostExpensive.displayDetails();
        mostExpensive.calculateTotalPrice();
    }

}
