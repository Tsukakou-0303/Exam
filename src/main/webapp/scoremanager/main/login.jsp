<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:import url="/common/base.jsp">
    <c:param name="title" value="ログイン" />
    <c:param name="sidebar" value="off" />

    <c:param name="content" value="">

    </c:param>
</c:import>


<!--ログインフォーム-->
<div class="container mt-5" style="max-width: 450px;">
    <div class="card shadow">
        <div class="card-body">
            <h3 class="text-center mb-4">ログイン</h3>

            <form action="LoginExecute.action" method="post" autocomplete="off">
                <div class="mb-3">
                    <label class="form-label">ID</label>
                    <input type="text" name="id" class="form-control" value="${fn:escapeXml(param.id)}">
                </div>

                <div class="mb-3">
                    <label class="form-label">パスワード</label>
                    <input type="password" name="password" class="form-control">
                </div>

                <button class="btn btn-primary w-100">ログイン</button>
            </form>

            <c:if test="${not empty error}">
                <p class="text-danger text-center mt-3">${error}</p>
            </c:if>
        </div>
    </div>
</div>
