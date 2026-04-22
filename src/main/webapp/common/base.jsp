<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${param.title}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            overflow-x: hidden;
        }
        .sidebar {
            width: 220px;
            min-height: 100vh;
            background-color: #f8f9fa;
            border-right: 1px solid #ddd;
        }
        .sidebar a {
            display: block;
            padding: 12px 20px;
            color: #333;
            text-decoration: none;
            font-weight: 500;
        }
        .sidebar a:hover {
            background-color: #e2e6ea;
        }
        .content-area {
            padding: 20px;
        }
        .content-with-sidebar {
            margin-left: 220px;
        }
        .header-bar {
            background-color: #0d6efd;
            color: white;
            padding: 12px 20px;
        }
    </style>
</head>

<body>
    <!-- ヘッダー（ログイン状態に応じて表示を切替） -->
<div class="header-bar d-flex justify-content-between align-items-center">
    <div class="fs-4 fw-bold">得点管理システム</div>

    <div>
        <c:choose>
            <c:when test="${not empty sessionScope.user}">
                <span class="me-3">${sessionScope.user.name} 様</span>
                <!-- Logout を GET のまま使う場合 -->
                <a href="Logout.action" class="btn btn-outline-light btn-sm">ログアウト</a>
                <%-- セキュリティ上 POST にしたい場合は下のフォームを有効化（サーバ側が POST を受け取ること） --%>
                <%-- 
                <form action="Logout.action" method="post" style="display:inline;">
                    <button type="submit" class="btn btn-outline-light btn-sm">ログアウト</button>
                </form>
                --%>
            </c:when>

            <c:otherwise>
                <a href="Login.action" class="btn btn-outline-light btn-sm">ログイン</a>
            </c:otherwise>
        </c:choose>
    </div>
</div>




    <!-- ★ sidebar != off のときだけサイドバーを表示 -->
    <c:if test="${param.sidebar != 'off'}">
        <div class="sidebar position-fixed">
            <a href="menu.jsp">メニュー</a>
            <a href="StudentList.action">学生管理</a>
            <a href="SubjectList.action">科目管理</a>
            <a href="TestList.action">成績管理</a>
        </div>

    </c:if>

    <!-- ★ サイドバーの有無で content-area の margin を切り替え -->
    <div class="content-area 
        <c:if test='${param.sidebar != "off"}'>content-with-sidebar</c:if>">
        ${param.content}
    </div>

</body>
</html>
