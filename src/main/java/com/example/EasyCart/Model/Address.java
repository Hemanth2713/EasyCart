
package com.example.EasyCart.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
@Entity
@Table(name = "addresses")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "address_id_seq")
    @SequenceGenerator(name = "address_id_seq", sequenceName = "address_id_seq", initialValue = 60001, allocationSize = 1)
    private Long addressId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @NotBlank(message = "House Number is Required")
    @Column(nullable = false)
    private String houseNumber;
    @NotBlank(message = "Street is Required")
    @Column(nullable = false)
    private String street;
    @NotBlank(message = "Area is Required")
    @Column(nullable = false)
    private String area;
    private String landmark;
    @NotBlank(message = "City is Required")
    @Column(nullable = false)
    private String city;
    @NotBlank(message = "State is Required")
    @Column(nullable = false)
    private String state;
    @NotBlank(message = "Pincode is Required")
    @Column(nullable = false)
    private String pincode;
    @NotBlank(message = "Country is Required")
    @Column(nullable = false)
    private String country;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
