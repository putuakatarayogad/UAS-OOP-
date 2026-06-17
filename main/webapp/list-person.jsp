<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h1>Daftar Person</h1>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nama</th>
        <th>Tipe</th>
        <th>Aksi</th>
    </tr>

    <c:forEach items="${persons}" var="p">
        <tr>
            <td>${p.id}</td>
            <td>${p.fullName}</td>
            <td>${p.role}</td>
            <td>
                <a href="detail-person?id=${p.id}">Detail</a>
            </td>
        </tr>
    </c:forEach>
</table>