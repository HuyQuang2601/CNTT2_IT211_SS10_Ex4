package btvn.ex4.service;

import btvn.ex4.dto.ApplyPromotionDTO;
import btvn.ex4.dto.PromotionRequestDTO;
import btvn.ex4.entity.Order;
import btvn.ex4.entity.Promotion;

public interface PromotionService {

    Promotion createPromotion(
            PromotionRequestDTO requestDTO
    );

    Order applyPromotion(
            ApplyPromotionDTO requestDTO
    );
}