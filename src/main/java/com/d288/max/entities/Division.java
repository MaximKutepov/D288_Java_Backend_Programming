package com.d288.max.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String division_name;
    private Date create_date;
    private Date last_update;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;
    private long country_id;

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Customer> customers;


    private void setCountry(Country country) {
        this.country = country;
    }




}
