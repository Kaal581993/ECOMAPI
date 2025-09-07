package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.order.OrderDTO;
import ecomm_backend.ecomm_backend.entity.product.order.Order;
import ecomm_backend.ecomm_backend.entity.product.order.OrderStatus;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-07T08:20:00+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public OrderDTO toDTO(Order order) {
        if ( order == null ) {
            return null;
        }

        OrderDTO orderDTO = new OrderDTO();

        orderDTO.setId( order.getId() );
        orderDTO.setCustomerId( order.getCustomerId() );
        if ( order.getStatus() != null ) {
            orderDTO.setStatus( order.getStatus().name() );
        }

        return orderDTO;
    }

    @Override
    public Order toEntity(OrderDTO orderDTO) {
        if ( orderDTO == null ) {
            return null;
        }

        Order order = new Order();

        order.setId( orderDTO.getId() );
        order.setCustomerId( orderDTO.getCustomerId() );
        if ( orderDTO.getStatus() != null ) {
            order.setStatus( Enum.valueOf( OrderStatus.class, orderDTO.getStatus() ) );
        }

        return order;
    }
}
