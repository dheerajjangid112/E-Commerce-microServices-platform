package coplem.dailycodebuffer.OrderService.repository;

//import org.hibernate.query.Order;
//import com.dailycodebuffer.OrderService.model.Order;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface OrderRepository extends JpaRepository<coplem.dailycodebuffer.OrderService.entity.Order, Long> {

}
