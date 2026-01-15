<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>

<style>
    .form-field{
    	display:flex;
    	flex-direction: row
    }
    input, select, textarea {
        margin-top: 8px;
    }
</style>

<body>


<h2>Registration Form</h2>

<form action="RegisterServlet" method="post">

    <div class="form-field">
    <label>User ID:</label>
    <input type="text" name="userID" required minlength="5" maxlength="12">
</div>

<div class="form-field">
    <label>Password:</label>
    <input type="password" name="password" required minlength="7" maxlength="12">
</div>

<div class="form-field">
    <label>Name:</label>
    <input type="text" name="name" pattern="[a-zA-Z]+" required>
</div>

<div class="form-field">
    <label>Address:</label>
    <input type="text" name="address">
</div>

<div class="form-field">
    <label>Country:</label>
    <select name="country" required>
        <option value="">-- Select Country --</option>
        <option value="US">United States</option>
        <option value="Canada">Canada</option>
        <option value="France">France</option>
    </select>
</div>

<div class="form-field">
    <label>Zip Code:</label>
    <input type="text" name="zipcode" pattern="[0-9]+" required>
</div>

<div class="form-field">
    <label>Email:</label>
    <input type="email" name="email" required>
</div>

<div class="form-field">
    <label>Sex:</label>
    <input type="radio" name="sex" value="Male" required> Male
    <input type="radio" name="sex" value="Female"> Female
</div>

<div class="form-field">
    <label>Language:</label>
    <input type="radio" name="language" value="English" required> English
    <input type="radio" name="language" value="Non-English"> Non-English
</div>

<div class="form-field">
    <label>About:</label>
    <textarea name="about" rows="4" cols="40"></textarea><br><br>
</div>

<div class="form-field">
    <input type="submit" value="Register">
</div>


</form>

</body>
</html>