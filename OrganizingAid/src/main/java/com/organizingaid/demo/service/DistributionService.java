package com.organizingaid.demo.service;

 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.organizingaid.demo.entites.Distribution;
import com.organizingaid.demo.entites.DistributionBeneficiary;
import com.organizingaid.demo.entites.Donation;
import com.organizingaid.demo.repositories.DistributionBeneficiaryRepository;
import com.organizingaid.demo.repositories.DistributionRepository;
import com.organizingaid.demo.repositories.DonationRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DistributionService {

    private final DistributionRepository distributionRepo;
    private final DistributionBeneficiaryRepository dbRepo;
    private final DonationRepository donationRepo;

    @Transactional
    public Distribution createDistribution(Distribution dist) {
        BigDecimal available = donationRepo.findAll().stream()
                .map(Donation::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (dist.getTotalAmount().compareTo(available) > 0) {
            throw new IllegalArgumentException("الرصيد الكلي للتبرعات غير كافي");
        }

        // خصم مبسط من أول تبرع موجود
        List<Donation> donations = donationRepo.findAll();
        if (!donations.isEmpty()) {
            Donation d = donations.get(0);
            d.setAmount(d.getAmount().subtract(dist.getTotalAmount()));
            donationRepo.save(d);
        }

        dist.setStatus(Distribution.Status.PENDING);

        Distribution saved = distributionRepo.save(dist);

        // ربط المستفيدين تلقائياً إذا موجودين
        for (DistributionBeneficiary item : dist.getItems()) {
            item.setDistribution(saved);
            dbRepo.save(item);
        }

        return saved;
    }

    @Transactional
    public Distribution completeDistribution(Long id) {
        Distribution dist = distributionRepo.findById(id).orElseThrow();

        BigDecimal actual = dist.getItems().stream()
                .filter(i -> i.getState() == DistributionBeneficiary.State.DELIVERED)
                .map(DistributionBeneficiary::getAmountAllocated)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal diff = dist.getTotalAmount().subtract(actual);

        if (diff.compareTo(BigDecimal.ZERO) > 0) {
            Donation d = donationRepo.findAll().get(0);
            d.setAmount(d.getAmount().add(diff));
            donationRepo.save(d);
        }

        dist.setActualDistributedAmount(actual);
        dist.setStatus(Distribution.Status.COMPLETED);
        return distributionRepo.save(dist);
    }

    public Distribution findById(Long id) { return distributionRepo.findById(id).orElseThrow(); }

    public List<Distribution> findAll() { return distributionRepo.findAll(); }
}
