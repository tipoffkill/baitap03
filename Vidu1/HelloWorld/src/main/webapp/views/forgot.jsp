<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Quên mật khẩu</title></head>
<body>
  <h2>Quên mật khẩu</h2>

  <c:if test="${alert != null}">
    <p style="color:red;"><c:out value="${alert}"/></p>
  </c:if>

  <form method="post" action="${pageContext.request.contextPath}/forgot">
    <p>Nhập <strong>email hoặc tên đăng nhập</strong> của bạn:</p>
    <input type="text" name="identity" required />
    <button type="submit">Gửi yêu cầu</button>
  </form>

  <p><a href="${pageContext.request.contextPath}/login">Quay lại đăng nhập</a></p>
</body></html>
