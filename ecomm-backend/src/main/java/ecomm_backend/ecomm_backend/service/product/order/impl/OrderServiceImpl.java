/**
 * File: OrderServiceImpl.java
 * Location: ecomm_backend.ecomm_backend.service.product.order.impl
 * Author: Viral Prajapati
 * Date: 2025-09-02
 * 
 * Implementation of OrderService using repositories and mappers.
 * This is a draft scaffold — logic will be fleshed out in later passes.
 */

package ecomm_backend.ecomm_backend.service.product.order.impl;

import ecomm_backend.ecomm_backend.dto.order.OrderDTO;
import ecomm_backend.ecomm_backend.entity.product.order.Order;
import ecomm_backend.ecomm_backend.entity.product.order.OrderStatus;
import ecomm_backend.ecomm_backend.mapper.OrderMapper;
import ecomm_backend.ecomm_backend.repository.product.order.OrderRepository;
import ecomm_backend.ecomm_backend.service.product.order.OrderService;

import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = Mappers.getMapper(OrderMapper.class);

    }

    @Override
    public OrderDTO createOrder(OrderDTO orderDTO) {
        Order order = orderMapper.toEntity(orderDTO);
        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public OrderDTO getOrderById(Long id) {
        return orderRepository.findById(id)
                .map(orderMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDTO updateOrder(Long id, OrderDTO orderDTO) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.valueOf(orderDTO.getStatus().toUpperCase()));
        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    @Override
    public OrderDTO checkout(Long customerId) {
        // Draft logic — real checkout will integrate cart & payments
        Order order = new Order();
        order.setCustomerId(customerId);
        order.setStatus(OrderStatus.PENDING);
        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public OrderDTO updateStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        return orderMapper.toDTO(orderRepository.save(order));
    }
}
