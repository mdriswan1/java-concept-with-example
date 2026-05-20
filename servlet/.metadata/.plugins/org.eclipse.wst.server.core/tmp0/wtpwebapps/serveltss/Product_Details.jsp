<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Product Details</title>
</head>

<body>

<!-- Include Header -->
<jsp:include page="/header.jsp"></jsp:include>

<h2>Product Details</h2>

<!-- Product ID Input -->
<label>Enter Product ID:</label>
<input type="text" id="productId" placeholder="e.g. P3">
<button onclick="getProductDetails();return false;">Get Details</button>

<br><br>
<label>Enter Product category:</label>
<input type="text" id="category" placeholder="e.g.mobile">
<button onclick="getProductcategory();return false;">Get Details</button>

<br><br>
<!-- Result Section -->
<div id="productResult"></div>

<div id="category"></div>
</body>

<!-- JavaScript -->
<script>
function getProductDetails() {

    const productId = document.getElementById("productId").value.trim();
    alert(productId);
    if (productId === "") {
        alert("Please enter a Product ID");
        
        return;
    }
   
	alert('<%= request.getContextPath() %>/api/product/id/' + productId)
    fetch('<%= request.getContextPath() %>/api/product/id/' + productId)
        .then(response => response.json())
        .then(p => {
	alert("hai")
            let html = "";

            if (p.error) {
                html = "<p style='color:red;'>" + p.error + "</p>";
            } else {
                html =
                    "<table border='1' cellpadding='8'>" +
                        "<tr><th>ID</th><td>" + p.id + "</td></tr>" +
                        "<tr><th>Name</th><td>" + p.name + "</td></tr>" +
                        "<tr><th>Category</th><td>" + p.category + "</td></tr>" +
                        "<tr><th>Price</th><td>" + p.price + "</td></tr>" +
                        "<tr><th>Available</th><td>" + (p.available ? "Yes" : "No") + "</td></tr>" +
                    "</table>";
            }

            document.getElementById("productResult").innerHTML = html;
        })
        .catch(error => {
            console.error("Error:", error);
        }); 
        
}
function getProductcategory() {

    const productId = document.getElementById("category").value.trim();
    alert(productId);
    if (productId === "") {
        alert("Please enter a Product ID");
        
        return;
    }
   
	alert('<%= request.getContextPath() %>/api/product/category/' + productId)
    fetch('<%= request.getContextPath() %>/api/product/category/' + productId)
        .then(response => response.json())
        .then(p => {
	alert("hai")
            let html = "";

            if (p.error) {
                html = "<p style='color:red;'>" + p.error + "</p>";
            } else {
            	alert("hello inside else")
            	 let html = `
                     <h3>Product List</h3>
                     <table border="1" cellpadding="8" cellspacing="0">
                         <tr>
                             <th>ID</th>
                             <th>Name</th>
                             <th>Category</th>
                             <th>Price</th>
                             <th>Available</th>
                         </tr>
                 `;
                
                 products.forEach(p => {
                 	
                 	html +=
                 	    "<tr>" +
                 	        "<td>" + p.id + "</td>" +
                 	        "<td>" + p.name + "</td>" +
                 	        "<td>" + p.category + "</td>" +
                 	        "<td>" + p.price + "</td>" +
                 	        "<td>" + (p.availability? "Yes" : "No") + "</td>" +
                 	    "</tr>";
                 });
     			
                 html += "</table>";   	    
                	    
            }

            document.getElementById("category").innerHTML = html;
        })
        .catch(error => {
            console.error("Error:", error);
        }); 
        
}
</script>





</html>
