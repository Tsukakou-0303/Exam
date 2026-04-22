<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:import url="/common/base.jsp">
    <c:param name="title">登録完了</c:param>

    <c:param name="content">

        <div class="container mt-5">

            <div class="alert alert-success text-center fs-5 py-4">
                学生情報の登録が完了しました
            </div>

            <div class="text-center mt-4">
                <a href="StudentList.action" class="btn btn-primary px-4">学生一覧へ戻る</a>
            </div>

        </div>

    </c:param>
</c:import>
