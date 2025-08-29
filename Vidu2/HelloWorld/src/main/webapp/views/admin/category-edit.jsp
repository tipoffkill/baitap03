<form method="post"
      action="${pageContext.request.contextPath}/admin/category?action=edit"
      enctype="multipart/form-data">
  <input type="hidden" name="id" value="${category.id}">
  <input type="hidden" name="oldIcon" value="${category.icon}">
  <p>Tên: <input type="text" name="name" value="${category.name}" required></p>

  <p>Icon hiện tại:
     <c:if test="${not empty category.icon}">
       <img src="${pageContext.request.contextPath}${category.icon}" alt="icon" style="height:60px;">
     </c:if>
  </p>

  <p>Chọn icon mới (nếu muốn thay):
     <input type="file" name="iconFile" accept="image/*">
  </p>

  <p><button type="submit">Cập nhật</button>
     <a href="${pageContext.request.contextPath}/admin/category?action=list">Hủy</a>
  </p>
</form>
