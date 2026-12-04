package com.oops.connected_classes;

import com.login.enums.Role;
import com.utility.IdUtility;

public class Main {

    void main(){
        // read info from end user and prepare learner object
        String name = "";

        String username="";
        String password="";
        Role role = Role.LEARNER;
        boolean isActive = true;

        String primaryEmail ="";
        String primaryContact="";

        String city="";

        //Prepare User obj
        User user = new User(
                IdUtility.getIdV2() ,
                username,
                role,
                password,
                isActive);
        // Prepare Contact obj
        Contact contact = new Contact(
                IdUtility.getIdV2(),
                primaryEmail,
                primaryContact
        );
        // Prepare Address obj
        Address address = new Address();
        address.setCity("mumbai");

        // Prepare Learner obj
        Learner learner = new Learner(
                IdUtility.getIdV2(),
                name,
                user,
                contact,
                address
        );

        IO.println(learner);
    }
}
