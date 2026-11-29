package com.sky.service.impl;

import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.entity.Orders;
import com.sky.mapper.DishMapper;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.WorkSpaceService;
import com.sky.vo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class WorkSpaceServiceImpl implements WorkSpaceService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private SetmealMapper setmealMapper;
    @Autowired
    private DishMapper dishMapper;

    public BusinessDataVO getBusinessData(LocalDateTime begin, LocalDateTime end) {
        Integer newUser = userMapper.getUserCount(begin, end);

        Map map = new HashMap<>();
        map.put("begin", begin);
        map.put("end", end);

        Integer totalOrderCount = orderMapper.countByMap(map);
        map.put("status", Orders.COMPLETED);
        Double turnover =  orderMapper.sumByMap(map);
        turnover=  turnover == null ? 0.0 : turnover;


        Integer validOrderCount = orderMapper.countByMap(map);

        double orderCompletionRate = 0.0;
        if (totalOrderCount != 0){
            orderCompletionRate =  validOrderCount.doubleValue() /totalOrderCount ;
        }
        double unitPrice = 0.0;
        if(validOrderCount != 0){
            unitPrice = turnover.doubleValue() / validOrderCount;
        }


        return BusinessDataVO.builder()
                .newUsers(newUser)
                .orderCompletionRate(orderCompletionRate)
                .unitPrice(unitPrice)
                .turnover(turnover)
                .validOrderCount(validOrderCount)
                .build();
    }


    public SetmealOverViewVO getOverviewSetmeals() {
      Integer sold =   setmealMapper.getSetmealByStatus(StatusConstant.ENABLE);
      Integer  discontinued =  setmealMapper.getSetmealByStatus(StatusConstant.DISABLE);

      return   new SetmealOverViewVO(sold,discontinued);
    }


    public DishOverViewVO getOverviewDishes() {
        Integer sold =   dishMapper.getDishByStatus(StatusConstant.ENABLE);
        Integer  discontinued =  dishMapper.getDishByStatus(StatusConstant.DISABLE);

        return   new DishOverViewVO(sold,discontinued);
    }


    public OrderOverViewVO getOverviewOrders() {
        Map map = new HashMap();
        map.put("begin", LocalDateTime.now().with(LocalTime.MIN));
        map.put("status", Orders.TO_BE_CONFIRMED);

        //待接单
        Integer waitingOrders = orderMapper.countByMap(map);

        //待派送
        map.put("status", Orders.CONFIRMED);
        Integer deliveredOrders = orderMapper.countByMap(map);

        //已完成
        map.put("status", Orders.COMPLETED);
        Integer completedOrders = orderMapper.countByMap(map);

        //已取消
        map.put("status", Orders.CANCELLED);
        Integer cancelledOrders = orderMapper.countByMap(map);

        //全部订单
        map.put("status", null);
        Integer allOrders = orderMapper.countByMap(map);

        return OrderOverViewVO.builder()
                .waitingOrders(waitingOrders)
                .deliveredOrders(deliveredOrders)
                .completedOrders(completedOrders)
                .cancelledOrders(cancelledOrders)
                .allOrders(allOrders)
                .build();
    }

}

