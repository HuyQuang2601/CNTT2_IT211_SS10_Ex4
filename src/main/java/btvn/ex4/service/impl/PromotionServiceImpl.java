package btvn.ex4.service.impl;

import btvn.ex4.dto.ApplyPromotionDTO;
import btvn.ex4.dto.PromotionRequestDTO;
import btvn.ex4.entity.Order;
import btvn.ex4.entity.Promotion;
import btvn.ex4.exception.BusinessException;
import btvn.ex4.repository.OrderRepository;
import btvn.ex4.repository.PromotionRepository;
import btvn.ex4.service.PromotionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;

    private final OrderRepository orderRepository;

    @Override
    public Promotion createPromotion(
            PromotionRequestDTO requestDTO
    ) {

        Promotion promotion = Promotion.builder()
                .code(requestDTO.getCode())
                .discountPercent(requestDTO.getDiscountPercent())
                .isActive(requestDTO.getIsActive())
                .build();

        log.info(
                "Tạo promotion thành công code={}",
                promotion.getCode()
        );

        return promotionRepository.save(promotion);
    }

    @Override
    public Order applyPromotion(
            ApplyPromotionDTO requestDTO
    ) {

        if (requestDTO.getPromoCode().equals("EXPIRED")) {

            throw new BusinessException(
                    "Mã giảm giá đã hết hạn"
            );
        }

        if (requestDTO.getPromoCode().equals("CRASH")) {

            throw new NullPointerException(
                    "Giả lập lỗi hệ thống"
            );
        }

        Promotion promotion = promotionRepository
                .findByCode(requestDTO.getPromoCode())
                .orElseThrow(() ->
                        new BusinessException(
                                "Mã giảm giá không tồn tại"
                        )
                );

        if (!promotion.getIsActive()) {

            throw new BusinessException(
                    "Mã giảm giá đã bị vô hiệu hóa"
            );
        }

        Order order = orderRepository
                .findById(requestDTO.getOrderId())
                .orElseThrow(() ->
                        new BusinessException(
                                "Order không tồn tại"
                        )
                );

        Double discountAmount =
                order.getTotalAmount()
                        * promotion.getDiscountPercent()
                        / 100;

        Double finalAmount =
                order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);

        order.setFinalAmount(finalAmount);

        log.info(
                "Áp dụng promotion thành công code={}, orderId={}",
                promotion.getCode(),
                order.getId()
        );

        return orderRepository.save(order);
    }
}