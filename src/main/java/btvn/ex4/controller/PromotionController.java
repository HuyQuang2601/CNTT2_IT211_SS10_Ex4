package btvn.ex4.controller;

import btvn.ex4.dto.ApplyPromotionDTO;
import btvn.ex4.dto.PromotionRequestDTO;
import btvn.ex4.entity.Order;
import btvn.ex4.entity.Promotion;
import btvn.ex4.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public Promotion createPromotion(
            @Valid @RequestBody
            PromotionRequestDTO requestDTO
    ) {

        return promotionService
                .createPromotion(requestDTO);
    }

    @PostMapping("/apply")
    public Order applyPromotion(
            @Valid @RequestBody
            ApplyPromotionDTO requestDTO
    ) {

        return promotionService
                .applyPromotion(requestDTO);
    }
}