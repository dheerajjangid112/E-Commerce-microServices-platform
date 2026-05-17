package coplem.dailycodebuffer.OrderService.service;
import java.time.Instant;

import com.dailycodebuffer.ProductService.model.ProductResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import coplem.dailycodebuffer.OrderService.entity.Order; // ✅ RIGHT
import coplem.dailycodebuffer.OrderService.exception.CustomeException;
import coplem.dailycodebuffer.OrderService.external.client.PaymentService;
import coplem.dailycodebuffer.OrderService.external.client.ProductService;
import coplem.dailycodebuffer.OrderService.external.client.request.PaymentRequest;
import coplem.dailycodebuffer.OrderService.model.OrderRequest;
import coplem.dailycodebuffer.OrderService.model.OrderResponse;
import coplem.dailycodebuffer.OrderService.repository.OrderRepository;
import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductService productService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public long placeOrder(OrderRequest orderRequest) {
       //Order Entity -> save the data with Status Order Created
        //Product Service -> Block Products(Reduxe the quantity)
        //Payment service -> payment -> Success -> Complete, Else
        //Cancelled

        log.info("Placing Order Request: {}", orderRequest);

        productService.reduceQuantity(orderRequest.getProductId(), orderRequest.getQuantity());

        log.info(("creating order with status CREATED"));
        Order order = Order.builder()
                .amount(orderRequest.getTotalAmount())
                .orderStatus("CREATED")
                .productId(orderRequest.getProductId())
                .orderDate(Instant.now())
                .quantity(orderRequest.getQuantity())
                .build();

        order = orderRepository.save(order);

        log.info("calling payment service to complete the payment");
        PaymentRequest paymentRequest =
        PaymentRequest.builder()
        .orderId(order.getId())
        .paymentMode(orderRequest.getPaymentMode())
        .amount(orderRequest.getTotalAmount())
        .build();

        String orderStatus = null;
        try {
            paymentService.doPayment(paymentRequest);
            log.info("Payment Done Successfully changing the order");
            orderStatus = "PLACED";
        } catch (Exception e) {
            log.info("Error occurred in payment with order if");
            orderStatus = "Payment_faild";
        }

        order.setOrderStatus(orderStatus);
        orderRepository.save(order);
        
        log.info("order place successfuly With Id: {}", order.getId());
         return order.getId();
    }
    @Override
    public OrderResponse getOrderDetails(long orderId) {
    log.info("Get the detail for order Id {} ", orderId);    
    Order order = orderRepository.findById(orderId)
    .orElseThrow(() -> new CustomeException("Order not found"+ orderId,
    "Not_Found",
    404
    ));

    log.info("Invoking Product Service to fetch the product: {}", order.getProductId());
    ProductResponse productResponse = restTemplate.getForObject(
        "http://product-service/product/"+ order.getProductId(),
    ProductResponse.class);

    OrderResponse.ProductDetails productDetails
    = OrderResponse.ProductDetails
            .builder()
            .productName(productResponse.getProductName())
            .productId(productResponse.getProductId())
            .build();


    OrderResponse orderResponse
    = OrderResponse.builder()
    .orderId(order.getId())
    .amount(order.getAmount())
    .orderDate(order.getOrderDate())
    .orderStatus(order.getOrderStatus())
    .productDetails(productDetails)
    .build();

    return orderResponse;
    }
}
