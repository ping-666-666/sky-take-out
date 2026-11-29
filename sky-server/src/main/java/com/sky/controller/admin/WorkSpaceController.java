package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.WorkSpaceService;
import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.LocalTime;

@RestController
@Slf4j
@RequestMapping("/admin/workspace")
@Api(tags = "工作台接口")
public class WorkSpaceController {
    @Autowired
    private WorkSpaceService workSpaceService;

    @GetMapping("/businessData")
    public Result<BusinessDataVO> getBusinessData(){
        log.info("查询今日数据");
        LocalDateTime begin = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime end = LocalDateTime.now().with(LocalTime.MAX);

       return Result.success(workSpaceService.getBusinessData(begin,end));

    }

    @GetMapping("/overviewSetmeals")
    public Result<SetmealOverViewVO>  getOverviewSetmeals(){
        log.info("查询套餐总览");
       return Result.success(workSpaceService.getOverviewSetmeals());
    }

    @GetMapping("/overviewDishes")
    public Result<DishOverViewVO> getOverviewDishes(){
        log.info("查询菜品总览 ");
        return Result.success(workSpaceService.getOverviewDishes());
    }

    @GetMapping("/overviewOrders")
    public Result<OrderOverViewVO> getOverviewOrders(){
        return Result.success(workSpaceService.getOverviewOrders());

    }
}
