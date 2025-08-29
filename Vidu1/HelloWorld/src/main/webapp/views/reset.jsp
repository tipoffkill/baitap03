<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Đặt lại mật khẩu</title></head>
<body>
  <h2>Đặt lại mật khẩu</h2>

  <c:if test="${alert != null}">
    <p style="color:red;"><c:out value="${alert}"/></p>
  </c:if>

  <form method="post" action="${pageContext.request.contextPath}/reset">
    <input type="hidden" name="token" value="${token}"/>
    <p>Mật khẩu mới:</p>
    <input type="password" name="password" required />
    <button type="submit">Cập nhật</button>
  </form>
</body></html>
