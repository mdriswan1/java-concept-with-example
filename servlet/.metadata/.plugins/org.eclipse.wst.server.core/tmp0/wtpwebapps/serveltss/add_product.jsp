<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Product</title>
</head>

<body>

<!-- ================= HEADER INCLUDE ================= -->
<jsp:include page="/header.jsp" />

<h2>Add New Product</h2>

<table cellpadding="6">
    <tr>
        <td>Product ID:</td>
        <td><input type="text" id="id"></td>
    </tr>
    <tr>
        <td>Product Name:</td>
        <td><input type="text" id="name"></td>
    </tr>
    <tr>
        <td>Category:</td>
        <td><input type="text" id="category"></td>
    </tr>
    <tr>
        <td>Price:</td>
        <td><input type="number" id="price"></td>
    </tr>
    <tr>
        <td>Available:</td>
        <td>
            <select id="available">
                <option value="true">Yes</option>
                <option value="false">No</option>
            </select>
        </td>
    </tr>
    <tr>
        <td colspan="2">
            <button onclick="addProduct()">Add Product</button>
        </td>
    </tr>
</table>

<br>
<div id="result"></div>

<!-- ================= JAVASCRIPT ================= -->
<script>
function addProduct() {

    const id = document.getElementById("id").value.trim();
    const name = document.getElementById("name").value.trim();
    const category = document.getElementById("category").value.trim();
    const price = document.getElementById("price").value;
    const available = document.getElementById("available").value;

    if (!id || !name || !category || !price) {
        alert("All fields are mandatory");
        return;
    }

    const formData =
        "id=" + encodeURIComponent(id) +
        "&name=" + encodeURIComponent(name) +
        "&category=" + encodeURIComponent(category) +
        "&price=" + encodeURIComponent(price) +
        "&available=" + encodeURIComponent(available);

    fetch("<%= request.getContextPath() %>/api/product", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: formData
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById("result").innerHTML =
            "<p style='color: green;'>" + data.message + "</p>";
        clearForm();
    })
    .catch(error => {
        console.error("Error:", error);
    });
}

function clearForm() {
    document.getElementById("id").value = "";
    document.getElementById("name").value = "";
    document.getElementById("category").value = "";
    document.getElementById("price").value = "";
    document.getElementById("available").value = "true";
}
</script>

<!-- ================= FOOTER INCLUDE ================= -->
<jsp:include page="/footer.jsp" />

</body>
</html>
