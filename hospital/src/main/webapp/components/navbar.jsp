<%@ page import="com.entity.User"%>

<%-- 
<nav class="navbar navbar-expand-lg navbar-light bg-success">
	<div class="container-fluid">
		<a class="navbar-brand" href="index.jsp"><i
			class="fas fa-clinic-medical"></i> MEDI HOME</a>

		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>

		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav ms-auto mb-2 mb-lg-0">

				<%
				User userObj = (User) session.getAttribute("userObj");

				// Display success message
				if (userObj == null) {
				%>

				<li class="nav-item"><a class="nav-link active"
					aria-current="page" href="admin_login.jsp"><i
						class="fas fa-sign-in-alt"></i>ADMIN</a></li>

				<li class="nav-item"><a class="nav-link active"
					aria-current="page" href="doctor_login.jsp">DOCTOR</a></li>

				<li class="nav-item"><a class="nav-link active"
					aria-current="page" href="">APPOINTMENT</a></li>

				<li class="nav-item"><a class="nav-link active"
					aria-current="page" href="user_login.jsp">USER</a></li>
			</ul>
			<%
			}
			%>

<%
if(userObj!=null){
%>



<li class="nav-item"><a class="nav-link active" aria-current="page"
	href="">APPOINTMENT</a></li>

<li class="nav-item"><a class="nav-link active" aria-current="page"
	href=""> VIEW APPOINTMENT</a></li>



<li class="nav-item dropdown"><a class="nav-link dropdown-toggle"
	href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown"
	aria-expanded="false"> </a>
	<ul class="dropdown-menu" aria-labelledby="navbarDropdown">
		<li><a class="dropdown-item" href="#">Change password</a></li>
		<li><a class="dropdown-item" href="#">Logout</a></li>

	</ul>
	</li>

<%
}
%>

</div>
	</div>
</nav>

--%>

<%@ page import="com.entity.User"%>
<nav class="navbar navbar-expand-lg navbar-light bg-success">
	<div class="container-fluid">
		<a class="navbar-brand" href="index.jsp"><i
			class="fas fa-clinic-medical"></i> MEDI HOME</a>

		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>

		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav ms-auto mb-2 mb-lg-0">
				<%
				User userObj = (User) session.getAttribute("userObj");

				if (userObj == null) {
				%>
				<!-- Guest Navigation -->
				<li class="nav-item"><a class="nav-link active"
					href="admin_login.jsp"><i class="fas fa-sign-in-alt"></i> ADMIN</a></li>
				<li class="nav-item"><a class="nav-link active"
					href="doctor_login.jsp">DOCTOR</a></li>
				<li class="nav-item"><a class="nav-link active" href="#">APPOINTMENT</a></li>
				<li class="nav-item"><a class="nav-link active"
					href="user_login.jsp">USER</a></li>
				<%
				} else {
			     	String fullName = userObj.getFull_name();
				%>
				<!-- Authenticated User Navigation -->
				<li class="nav-item"><a class="nav-link active" href="#">APPOINTMENT</a></li>
				<li class="nav-item"><a class="nav-link active" href="#">VIEW APPOINTMENT</a></li>


				   <div class="dropdown">
					<button class="btn btn-success dropdown-toggle" type="button"
						id="dropdownMenuButton1" data-bs-toggle="dropdown"
						aria-expanded="false">
						
						<i class="fa-solid fa-circle-user" ></i><span class="ms-1"><%=fullName%></button>
					<ul class="dropdown-menu" aria-labelledby="dropdownMenuButton1">
					
						<li><a class="dropdown-item" href="#">Change Password</a></li>
						<li><a class="dropdown-item " href="userLogout">Logout</a></li>
					</ul>
				</div>
				<%
				}
				%>
			</ul>
		</div>
	</div>
</nav>






