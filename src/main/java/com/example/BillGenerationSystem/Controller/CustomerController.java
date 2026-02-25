import com.example.BillGenerationSystem.services.CustomerService;



import com.example.BillGenerationSystem.DTO.OrderRequest;
import com.example.BillGenerationSystem.DTO.OrderResponse;
import com.example.BillGenerationSystem.model.Customer;
import com.example.BillGenerationSystem.service.CustomerService;
import com.example.BillGenerationSystem.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("customer")
public class CustomerController {

    @Autowired

    private CustomerService customerService;

    @Autowired
    private OrderService orderService;

    @PostMapping("register")
    public String register(@RequestBody Customer customer) {
        customerService.register(customer);
        return "registration successful";
    }

    @PostMapping("place-order")
    public OrderResponse placeOrder(@RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }
}
