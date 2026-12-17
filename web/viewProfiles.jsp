<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>All Profiles</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
  <h3 class="mb-4">All Profiles</h3>

  <form action="ViewProfilesServlet" method="get" class="d-flex gap-2 mb-3">
    <input type="text" name="keyword" class="form-control"
           placeholder="Cari nama atau Student ID"
           value="<c:out value='${param.keyword}'/>">
    <button type="submit" class="btn btn-primary">Search</button>
    <a href="ViewProfilesServlet" class="btn btn-outline-secondary">Reset</a>
  </form>

  <table class="table table-striped table-bordered bg-white">
    <tr>
      <th>Student ID</th><th>Name</th><th>Program</th>
      <th>Email</th><th>Hobbies</th><th>About Me</th>
    </tr>
    <c:forEach var="p" items="${profiles}">
      <tr>
        <td><c:out value="${p.studentId}"/></td>
        <td><c:out value="${p.name}"/></td>
        <td><c:out value="${p.program}"/></td>
        <td><c:out value="${p.email}"/></td>
        <td><c:out value="${p.hobbies}"/></td>
        <td><c:out value="${p.intro}"/></td>
      </tr>
    </c:forEach>
  </table>

  <c:if test="${empty profiles}">
    <p class="text-muted">Tiada profile dijumpai.</p>
  </c:if>

  <a href="index.html" class="btn btn-primary">Add New Profile</a>
</div>
</body>
</html>