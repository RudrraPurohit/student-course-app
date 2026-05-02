<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Student List</h2>

<a href="/add">Add Student</a>

<table border="1">
<tr>
<th>ID</th>
<th>Name</th>
<th>Action</th>
</tr>

<c:forEach var="s" items="${students}">
<tr>
<td>${s.id}</td>
<td>${s.name}</td>
<td>
<a href="/delete/${s.id}">Delete</a>
</td>
</tr>
</c:forEach>

</table>