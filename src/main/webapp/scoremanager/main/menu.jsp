<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:import url="/common/base.jsp">
    <c:param name="title">メニュー</c:param>
    <c:param name="sidebar">off</c:param>

    <c:param name="content">

        <div class="container mt-5">

            <h2 class="mb-4">メニュー</h2>

            <div class="row g-4">

                <!-- 学生管理 -->
                <div class="col-md-4">
                    <a href="StudentList.action" class="text-decoration-none">
                        <div class="card shadow-sm p-4 text-center">
                            <h4>学生管理</h4>
                            <p class="text-muted">学生一覧・登録・変更</p>
                        </div>
                    </a>
                </div>

                <!-- 科目管理 -->
                <div class="col-md-4">
                    <a href="SubjectList.action" class="text-decoration-none">
                        <div class="card shadow-sm p-4 text-center">
                            <h4>科目管理</h4>
                            <p class="text-muted">科目一覧・登録・変更</p>
                        </div>
                    </a>
                </div>

                <!-- 成績管理 -->
                <div class="col-md-4">
                    <a href="TestList.action" class="text-decoration-none">
                        <div class="card shadow-sm p-4 text-center">
                            <h4>成績管理</h4>
                            <p class="text-muted">成績登録・変更・参照</p>
                        </div>
                    </a>
                </div>

            </div>

        </div>

    </c:param>
</c:import>
