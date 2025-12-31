package com.example.gifts.specification;

import com.example.gifts.entity.Gift;
import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import org.springframework.data.jpa.domain.Specification;

public class GiftSpecifications {

    public static Specification<Gift> containsStatus(GiftStatus giftStatus) {
        if(giftStatus != null){
            return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("giftStatus"), giftStatus);

        } else {
            return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
        }
    }

    public static Specification<Gift> containsCategory(Category category) {
        if(category != null){
            return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("category"), category);

        } else {
            return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
        }
    }

    public static Specification<Gift> isWrapped(Boolean isWrapped) {
        if(isWrapped != null){
            return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("isWrapped"), isWrapped);

        } else {
            return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
        }
    }
}
