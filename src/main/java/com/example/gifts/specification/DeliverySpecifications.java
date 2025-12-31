package com.example.gifts.specification;

import com.example.gifts.entity.Delivery;
import com.example.gifts.entity.Gift;
import com.example.gifts.enums.DeliveryStatus;
import com.example.gifts.enums.GiftStatus;
import org.springframework.data.jpa.domain.Specification;

public class DeliverySpecifications {
    public static Specification<Delivery> containsStatus(DeliveryStatus deliveryStatus) {
        if(deliveryStatus != null){
            return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("deliveryStatus"), deliveryStatus);
        } else {
            return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
        }
    }

    public static Specification<Delivery> containsName(String name) {
        if(name == null || name.isBlank()){
            return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
        } else {
            return (root, query, criteriaBuilder) -> criteriaBuilder
                    .like(criteriaBuilder.lower(root.get("recipientName")), "%" + name.toLowerCase() + "%");
        }
    }
}
