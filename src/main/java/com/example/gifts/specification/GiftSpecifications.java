package com.example.gifts.specification;

import com.example.gifts.entity.Gift;
import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import org.springframework.data.jpa.domain.Specification;

public class GiftSpecifications {

    public static Specification<Gift> containsStatus(GiftStatus giftStatus) {
        if(giftStatus == null){
            return null;
        }
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("giftStatus"), giftStatus);
    }


    public static Specification<Gift> containsCategory(Category category) {
        if(category == null){
            return null;
        }
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("category"), category);
    }

    public static Specification<Gift> isWrapped(Boolean isWrapped) {
        if(isWrapped == null){
            return null;
        }

        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("isWrapped"), isWrapped);
    }
}
