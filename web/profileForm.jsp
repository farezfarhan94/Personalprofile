<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="controller.ProfileBean" %>
<%!
    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
    private static boolean hasHobby(String hobbies, String h) {
        return hobbies != null && java.util.Arrays.asList(hobbies.split("\\s*,\\s*")).contains(h);
    }
%>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
    if (p == null) p = new ProfileBean();
    String mode = (String) request.getAttribute("mode");
    if (mode == null) mode = "save";
    String error = (String) request.getAttribute("error");
    String[] hobbyList = {"Reading", "Gaming", "Sports", "Music"};
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><%= "update".equals(mode) ? "Edit Profile" : "New Profile" %></title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
  <style>
    body { background: linear-gradient(135deg, #667eea, #764ba2); min-height: 100vh; font-family: 'Segoe UI', sans-serif; }
    .card { border-radius: 20px; }
  </style>
</head>
<body>
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-12 col-md-8 col-lg-6">
      <div class="card shadow-lg p-4">
        <h3 class="text-center mb-4">
          <i class="bi bi-person-circle"></i>
          <%= "update".equals(mode) ? "Edit Profile" : "My Personal Profile" %>
        </h3>

        <% if (error != null) { %>
          <div class="alert alert-danger"><%= esc(error) %></div>
        <% } %>

        <form action="ProfileServlet" method="POST">
          <input type="hidden" name="action" value="<%= "update".equals(mode) ? "update" : "save" %>">
          <% if ("update".equals(mode)) { %>
          <input type="hidden" name="id" value="<%= p.getId() %>">
          <% } %>

          <div class="mb-3">
            <label class="form-label"><i class="bi bi-person"></i> Name</label>
            <input type="text" name="name" class="form-control" required value="<%= esc(p.getName()) %>">
          </div>
          <div class="mb-3">
            <label class="form-label"><i class="bi bi-card-text"></i> Student ID</label>
            <input type="text" name="studentId" class="form-control" required value="<%= esc(p.getStudentId()) %>">
          </div>
          <div class="mb-3">
            <label class="form-label"><i class="bi bi-mortarboard"></i> Program</label>
            <input type="text" name="program" class="form-control" required value="<%= esc(p.getProgram()) %>">
          </div>
          <div class="mb-3">
            <label class="form-label"><i class="bi bi-envelope"></i> Email</label>
            <input type="email" name="email" class="form-control" required value="<%= esc(p.getEmail()) %>">
          </div>
          <div class="mb-3">
            <label class="form-label d-block"><i class="bi bi-heart"></i> Hobbies</label>
            <% int i = 1; for (String h : hobbyList) { %>
            <div class="form-check form-check-inline">
              <input class="form-check-input" type="checkbox" name="hobbies" value="<%= h %>" id="h<%= i %>"
                     <%= hasHobby(p.getHobbies(), h) ? "checked" : "" %>>
              <label class="form-check-label" for="h<%= i %>"><%= h %></label>
            </div>
            <% i++; } %>
          </div>
          <div class="mb-3">
            <label class="form-label"><i class="bi bi-chat-quote"></i> Short Self-Introduction</label>
            <textarea name="intro" rows="3" class="form-control"><%= esc(p.getIntro()) %></textarea>
          </div>
          <button type="submit" class="btn btn-primary w-100">
            <i class="bi bi-send"></i> <%= "update".equals(mode) ? "Save Changes" : "Submit" %>
          </button>
          <a href="ProfileServlet" class="btn btn-outline-secondary w-100 mt-2">
            <i class="bi bi-arrow-left"></i> Back to List
          </a>
        </form>
      </div>
    </div>
  </div>
</div>
</body>
</html>
