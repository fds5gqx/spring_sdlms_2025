<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%--
  Created by IntelliJ IDEA.
  User: heosinjae
  Date: 25. 9. 17.
  Time: 오전 1:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <h1>all</h1>
  <div>
      <sec:authorize access="isAuthenticated()">
          로그아웃
      </sec:authorize>
      <sec:authorize access="isAnonymous()">
          로그인
      </sec:authorize>
  </div>

</body>
</html>
