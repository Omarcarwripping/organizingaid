package com.organizingaid.demo.entites;
 

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "distributions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Distribution  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // وصف التوزيع

    private BigDecimal totalAmount;

    private BigDecimal actualDistributedAmount = BigDecimal.ZERO;

    
    private Integer expectedCount;

   
    private String publicPassword;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    @OneToMany(mappedBy = "distribution",
               cascade = CascadeType.ALL,
               orphanRemoval = true,
               fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<DistributionBeneficiary> items = new ArrayList<>();

    @ManyToOne
    private AssociationUser performedBy; // الجمعية المنشئة أو منسق التوزيع

    private String lastModifiedBy;
    private LocalDateTime lastModifiedAt;

    public enum Status {
        PENDING, COMPLETED, CANCELED
    }
    public void addItem(DistributionBeneficiary item){
        items.add(item);
        item.setDistribution(this);
    }

    public void removeItem(DistributionBeneficiary item){
        items.remove(item);
        item.setDistribution(null);
    }
}
