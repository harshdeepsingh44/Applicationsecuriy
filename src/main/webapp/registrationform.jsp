<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Registration – Reused (A1 → A2)</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
  <main class="main-card">
    <div class="form-area">
      <h1>Registration Form</h1>
      <p class="help">Fill the form.</p>

      <form action="<%=request.getContextPath()%>/SignupServlet" method="post" autocomplete="off">
        <table class="form-table" cellspacing="8" cellpadding="2">
          <tr>
            <td><label for="username">Username</label></td>
            <td><input id="username" name="username" type="text" maxlength="20" required></td>
          </tr>

          <tr>
            <td><label for="userEmail">Email</label></td>
            <td><input id="userEmail" name="userEmail" type="email" required></td>
          </tr>

          <tr>
            <td><label for="password">Password</label></td>
            <td><input id="password" name="password" type="password" minlength="6" required></td>
          </tr>

          <tr>
            <td><label for="preferredName">Preferred Name</label></td>
            <td><input id="preferredName" name="preferredName" type="text" maxlength="20"></td>
          </tr>

          <tr>
            <td><label for="address">Address</label></td>
            <td><input id="address" name="address" type="text" maxlength="100"></td>
          </tr>

          <tr>
            <td><label for="userId">User ID</label></td>
            <td>
              <input id="userId" name="userId" type="text"
                     inputmode="numeric" pattern="^[0-9]{5,12}$"
                     minlength="5" maxlength="12" required>
            </td>
          </tr>

          <tr>
            <td><label for="name">Name</label></td>
            <td><input id="name" name="name" type="text" maxlength="20" required></td>
          </tr>

          <tr>
            <td><label for="country">Country</label></td>
            <td>
              <select id="country" name="country" required>
                <option value="">-- Select Country --</option>
                <option>US</option>
                <option>Canada</option>
                <option>England</option>
              </select>
            </td>
          </tr>
          <tr>
            <td><label for="zipCode">Zip Code</label></td>
            <td>
              <input id="zipCode" name="zipCode" type="text"
                     inputmode="numeric" pattern="^[0-9]{5}$"
                     minlength="5" maxlength="5" required>
            </td>
          </tr>

          <tr>
            <td></td>
            <td class="actions">
              <button type="submit">Submit</button>
              <button type="reset">Reset</button>
            </td>
          </tr>
        </table>
      </form>
    </div>

    <!-- Right image  -->
    <div class="pet-side">
      <img src="https://cdn.pixabay.com/photo/2017/02/20/18/03/lion-2083492_1280.jpg" alt="My Pet">
    </div>

    <!-- Bottom banner  -->
    <img class="main-image"
         src="https://upload.wikimedia.org/wikipedia/commons/6/6d/Sidhu_Moose_Wala_during_the_shooting_of_his_film_Moosa_Jatt.jpg"
         alt="Main Image">
  </main>
</body>
</html>
