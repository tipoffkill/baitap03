<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Categories</title>
</head>
<body>
    <h2>Category List</h2>
    <p>
        <a href="${pageContext.request.contextPath}/admin/category?action=add">
            + Thêm mới
        </a>
    </p>

    <table border="1" cellpadding="6">
        <tr>
            <th>ID</th>
            <th>Tên</th>
            <th>Icon</th>
            <th>Hành động</th>
        </tr>
        <c:forEach var="c" items="${cateList}">
            <tr>
                <!-- Cột ID -->
                <td>${c.id}</td>

                <!-- Cột Tên -->
                <td>${c.name}</td>

                <!-- Cột Icon -->
                <td>
                    <c:if test="${not empty c.icon}">
                        <img src="${pageContext.request.contextPath}${c.icon}" 
                             alt="icon" style="max-height:80px;">
                    </c:if>
                </td>

                <!-- Cột Hành động -->
                <td>
                    <a href="${pageContext.request.contextPath}/admin/category?action=edit&id=${c.id}">Sửa</a>
                    |
                    <a href="${pageContext.request.contextPath}/admin/category?action=delete&id=${c.id}"
                       onclick="return confirm('Xóa danh mục này?')">Xóa</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
