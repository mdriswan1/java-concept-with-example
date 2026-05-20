<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div style="background-color: #f0f0f0; padding:15px">
	<p align="center"><%= application.getInitParameter("appName") %> </p>
		<nav style="margin-top: 10px">
			<a href="about.jsp" style="margin-right: 15px;">about us</a>
			<!-- PRODUCTS DROPDOWN -->
        <div class="dropdown">
            <a href="#" class="dropbtn">Products ▾</a>
            <div class="dropdown-content">
                <a href="#" onclick="loadProducts(); return false;">All Products</a>
                <a href="<%= request.getContextPath() %>/Product_Details.jsp"> Product Detail </a>
                <a href="<%= request.getContextPath() %>/add_product.jsp">Add Product</a>
            </div>
            <a href="about.jsp" style="margin-right: 15px;">about us</a>
        </div>
<!-- DROPDOWN STYLES -->
		</nav>
		<a href="logout">logout</a>
		
	</div>
	<style>
.dropdown {
    position: relative;
    display: inline-block;
}

.dropbtn {
    text-decoration: none;
    color: black;
    padding: 8px;
    cursor: pointer;
}

.dropdown-content {
    display: none;
    position: absolute;
    background-color: #ffffff;
    min-width: 180px;
    box-shadow: 0px 4px 8px rgba(0,0,0,0.2);
    z-index: 1000;
}

.dropdown-content a {
    color: black;
    padding: 10px 14px;
    text-decoration: none;
    display: block;
}

.dropdown-content a:hover {
    background-color: #f1f1f1;
}

.dropdown:hover .dropdown-content {
    display: block;
}

.dropdown:hover .dropbtn {
    font-weight: bold;
}
</style>

</body>
</html>