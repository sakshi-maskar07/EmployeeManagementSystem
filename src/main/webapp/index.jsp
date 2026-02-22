<%@ page import="java.util.List" %>
<%@ page import="com.ems.model.Ems" %>

<!DOCTYPE html>
<html>
<head>
    <title>Employee Management System</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-4">

    <h2 class="text-center mb-4">Employee Management System</h2>

    <!-- ADD EMPLOYEE -->
    <div class="card mb-4">
        <div class="card-header bg-primary text-white">Add Employee</div>
        <div class="card-body">
            <form action="EmsController" method="post" class="row g-3">
                <input type="hidden" name="action" value="insert">

                <div class="col-md-6">
                    <input type="text" name="name" class="form-control" placeholder="Name" required>
                </div>

                <div class="col-md-6">
                    <input type="email" name="email" class="form-control" placeholder="Email" required>
                </div>

                <div class="col-md-6">
                    <input type="text" name="department" class="form-control" placeholder="Department" required>
                </div>

                <div class="col-md-6">
                    <input type="number" step="0.01" name="salary" class="form-control" placeholder="Salary" required>
                </div>

                <div class="col-12">
                    <button class="btn btn-success w-100">Add Employee</button>
                </div>
            </form>
        </div>
    </div>

    <!-- EMPLOYEE LIST -->
    <div class="card">
        <div class="card-header bg-dark text-white">Employee List</div>
        <div class="card-body">

            <table class="table table-bordered table-hover">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Department</th>
                    <th>Salary</th>
                    <th width="160">Actions</th>
                </tr>

                <%
                    List<Ems> list = (List<Ems>) request.getAttribute("empList");
                    if (list != null) {
                        for (Ems e : list) {
                %>
                <tr>
                    <td><%= e.getId() %></td>
                    <td><%= e.getName() %></td>
                    <td><%= e.getEmail() %></td>
                    <td><%= e.getDepartment() %></td>
                    <td><%= e.getSallary() %></td>
                    <td>
                        <a href="EmsController?action=edit&id=<%= e.getId() %>"
                           class="btn btn-warning btn-sm">
                           Edit
                        </a>

                        <a href="EmsController?action=delete&id=<%= e.getId() %>"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Delete this employee?')">
                           Delete
                        </a>
                    </td>
                </tr>
                <% } } %>
            </table>
        </div>
    </div>
</div>

<!-- EDIT MODAL -->
<%
    Ems editEmp = (Ems) request.getAttribute("editEmp");
    if (editEmp != null) {
%>
<div class="modal fade show" style="display:block;background:rgba(0,0,0,0.5)">
    <div class="modal-dialog">
        <div class="modal-content">

            <form action="EmsController" method="post">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="id" value="<%= editEmp.getId() %>">

                <div class="modal-header">
                    <h5 class="modal-title">Edit Employee</h5>
                </div>

                <div class="modal-body">
                    <input class="form-control mb-2" name="name"
                           value="<%= editEmp.getName() %>" required>

                    <input class="form-control mb-2" name="email"
                           value="<%= editEmp.getEmail() %>" required>

                    <input class="form-control mb-2" name="department"
                           value="<%= editEmp.getDepartment() %>" required>

                    <input class="form-control mb-2" name="salary"
                           value="<%= editEmp.getSallary() %>" required>
                </div>

                <div class="modal-footer">
                    <button class="btn btn-success">Update</button>
                    <a href="EmsController" class="btn btn-secondary">Cancel</a>
                </div>
            </form>

        </div>
    </div>
</div>
<% } %>

</body>
</html>
