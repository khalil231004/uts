package org.acme;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;


@Entity
public class Bahasa extends PanacheEntity {

    public String nama;
    public String penemu;


    public static Bahasa findByNama(String nama){
        return find("nama", nama).firstResult();
    }


    public static boolean deleteByNama(String nama) {
        return delete("nama = ?1", nama) > 0;
    }
}

