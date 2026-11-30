package com.app.ecom;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import lombok.Data;

@Data
public class User {
    private Long id;
    private String firstName;
    private String lastName;
}
