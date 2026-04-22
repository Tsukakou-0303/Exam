<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>ログアウト完了</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .header-bar {
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            height: 56px;
            background-color: #0d6efd;
            color: #fff;
            padding: 10px 20px;
            z-index: 1030;
            display: flex;
            align-items: center;
            justify-content: space-between;
        }
        .content-area {
            padding: 80px 20px 20px 20px;
        }
        @media (max-width: 767px) {
            .content-area { padding-top: 100px; }
        }
    </style>
</head>
<body>

    <!-- ヘッダー（ログイン状態に応じて表示を切替） -->
    <div class="header-bar d-flex justify-content-between align-items-center">
        <div class="fs-5 fw-bold">得点管理システム</div>

        <div>
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <span class="me-3">${sessionScope.user.name} 様</span>
                    <a href="Logout.action" class="btn btn-outline-light btn-sm">ログアウト</a>
                </c:when>
                <c:otherwise>
                    <a href="Login.action" class="btn btn-outline-light btn-sm">ログイン</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <!-- メインコンテンツ（ログアウト完了メッセージ） -->
    <div class="content-area">
        <div class="container" style="max-width: 720px;">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h3 class="mb-3">ログアウトしました</h3>

                    <div class="d-flex justify-content-center gap-2">
                        <a href="menu.jsp" class="btn btn-primary">メニューへ戻る</a>
                        <a href="Login.action" class="btn btn-outline-secondary">ログイン画面へ</a>
                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>
