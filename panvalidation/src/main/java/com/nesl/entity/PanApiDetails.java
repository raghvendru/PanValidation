package com.nesl.entity;

import javax.persistence.*;

import lombok.Data;

@Data
@Entity
@Table(name="pan_api_dtls",
       schema="nesl_api",
       catalog="nesl_api")
public class PanApiDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="txn_id")
    private String txn_id;

    @Column(name="rqst_tm")
    private String rqst_tm;

    @Column(name="pan")
    private String pan;

    @Column(name="name")
    private String name;

    @Column(name="fathername")
    private String fathername;

    @Column(name="dob")
    private String dob;

    @Column(name="rqst_data")
    private String rqst_data;

    @Column(name="rspns_data")
    private String rspns_data;

    @Column(name="pan_status")
    private String pan_status;

    @Column(name="name_status")
    private String name_status;

    @Column(name="fathername_status")
    private String fathername_status;

    @Column(name="dob_status")
    private String dob_status;

    @Column(name="seeding_status")
    private String seeding_status;
}
