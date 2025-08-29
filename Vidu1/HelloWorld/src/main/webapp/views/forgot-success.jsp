<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Yêu cầu đã tạo</title></head>
<body>
  <h2><c:out value="${message}"/></h2>
  <p>(Demo) Link đặt lại mật khẩu: 
     <a href="${resetLink}"><c:out value="${resetLink}"/></a></p>
  <p><em>Thực tế nên gửi link này qua email.</em></p>
</body></html>
