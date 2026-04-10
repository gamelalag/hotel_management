<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<div class="container mt-5">
    <h2 class="text-center mb-4">Danh sách phòng trống</h2>
    <div class="row">
        <c:forEach items="${rooms}" var="r">
            <div class="col-md-4 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title">${r.name}</h5>
                        <p class="card-text">Loại: ${r.type}</p>
                        <p class="card-text text-primary">Giá: ${r.price} VNĐ</p>

                            <%-- Kiểm tra trạng thái để hiển thị nút --%>
                        <c:choose>
                            <c:when test="${r.status == 'Available'}">
                                <span class="badge bg-success mb-2">Còn trống</span>
                                <a href="booking?id=${r.id}" class="btn btn-outline-primary w-100">Đặt ngay</a>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bg-danger mb-2">Hết phòng</span>
                                <button class="btn btn-secondary w-100" disabled>Đã đặt</button>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>