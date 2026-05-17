package coplem.dailycodebuffer.OrderService.service;

import coplem.dailycodebuffer.OrderService.model.OrderRequest;
import coplem.dailycodebuffer.OrderService.model.OrderResponse;

public interface OrderService {
    long placeOrder(OrderRequest orderRequest);

    OrderResponse getOrderDetails(long orderId);
}
