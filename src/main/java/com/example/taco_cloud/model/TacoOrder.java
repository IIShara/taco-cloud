package com.example.taco_cloud.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.validator.constraints.CreditCardNumber;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data 
@Table("Taco_Cloud_Order")
public class TacoOrder {

    private static final long serialVersionUID = 1L;

    @Id 
    private Long id;

    private Date placedAt;
    
    @Column("delivery")
    @NotBlank(message = "deliveryName обязательный парметр")
    private String deliveryName;

    @NotBlank(message = "deliveryStreet обязательный парметр")
    private String deliveryStreet;

    @NotBlank(message = "deliveryCity обязательный парметр")
    private String deliveryCity;

    @NotBlank(message = "deliveryState обязательный парметр")
    private String deliveryState;

    @NotBlank(message = "deliveryZip обязательный парметр")
    private String deliveryZip;

    @CreditCardNumber(message = "Невалидный номер кредитной карты")
    private String ccNumber;

    @Pattern(regexp="^(0[1-9]|1[0-2])([\\/])([2-9][0-9])$", message = "Формут должен быть ММ/ГГ")
    private String ccExpiration;

    @Digits(integer = 3, fraction = 0, message = "Невалидный CVV")
    private String ccCVV;

    private List<Taco> tacos = new ArrayList<>();

    public void addTaco(Taco taco) {
        this.tacos.add(taco);
    }
}
