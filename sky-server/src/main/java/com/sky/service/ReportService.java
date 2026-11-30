package com.sky.service;

import com.sky.vo.OrderReportVO;
import com.sky.vo.SalesTop10ReportVO;
import com.sky.vo.TurnoverReportVO;
import com.sky.vo.UserReportVO;

import javax.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.time.LocalDateTime;


public interface ReportService {

    TurnoverReportVO turnoverReport(LocalDate begin, LocalDate end);

    UserReportVO countUser(LocalDate begin, LocalDate end);

    OrderReportVO getOrdersReport(LocalDate  begin, LocalDate end);

    SalesTop10ReportVO getTop10(LocalDate begin, LocalDate end);

    void exportBusinessData(HttpServletResponse response);
}
