<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<body>
<h2>Tambah Person Baru</h2>

<form action="add-person" method="POST">
    Nama Depan: <input type="text" name="firstName"><br>
    Nama Belakang: <input type="text" name="lastName"><br>
    Tahun Lahir: <input type="number" name="birthYear"><br>

    Tipe:
    <select name="type">
        <option value="STUDENT">Student</option>
        <option value="LECTURER">Lecturer</option>
        <option value="STAFF">Staff</option>
    </select><br>

    <button type="submit">Simpan</button>
</form>

</body>
</html>