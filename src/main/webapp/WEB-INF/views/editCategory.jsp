<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/12/2025
  Time: 7:25 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm mới danh mục</title>
    <link rel="stylesheet" href="/css/add-styles.css">
</head>
<body>
<div class="container">
    <h1>Cập nhật danh mục</h1>



    <form action="/categories/edit/${category.cateId}" method="post">
        <div class="form-group">
            <label for="cateName">Tên danh mục:</label>
            <c:if test="${ not empty existError}" >
                <p class="error-message">
                    Tên danh mục đã tồn tại.
                </p>
            </c:if>
            <c:if test="${ not empty emptyError}" >
                <p class="error-message">
                    Tên danh mục không được để trống.
                </p>
            </c:if>
            <input type="hidden" name="cateId" value="${category.cateId}"/>
            <input type="text" id="cateName" name="cateName" value="${category.cateName}">
        </div>

        <div class="form-group">
            <label for="description">Mô tả:</label>
            <textarea id="description" name="description" >${category.description}</textarea>
        </div>

        <div class="form-group">
            <label>Trạng thái:</label>
            <div class="radio-group">
                <div class="radio-item">
                    <input type="radio" id="active" name="status" value="true" checked>
                    <label for="active">Có</label>
                </div>
                <div class="radio-item">
                    <input type="radio" id="inactive" name="status" value="false">
                    <label for="inactive">Không</label>
                </div>
            </div>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Cập nhật</button>
            <a href="/categories" class="btn btn-secondary">Quay lại</a>
        </div>
    </form>
</div>
</body>
</html>