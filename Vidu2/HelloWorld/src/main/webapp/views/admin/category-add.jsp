<form method="post"
      action="${pageContext.request.contextPath}/admin/category?action=add"
      enctype="multipart/form-data">
  <p>Tên: <input type="text" name="name" required></p>

  <p>Chọn icon:
     <input type="file" name="iconFile" accept="image/*">
  </p>

  <p><button type="submit">Lưu</button>
     <a href="${pageContext.request.contextPath}/admin/category?action=list">Hủy</a>
  </p>
</form>
