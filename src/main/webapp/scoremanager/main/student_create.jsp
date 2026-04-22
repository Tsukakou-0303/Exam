<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!-- ★ エラー表示（import の外に置くのが重要） -->
<c:if test="${not empty errors}">
    <div class="alert alert-danger text-center m-3">
        <c:forEach var="e" items="${errors}">
            ${e.value}<br>
        </c:forEach>
    </div>
</c:if>

<c:import url="/common/base.jsp">
    <c:param name="title">学生新規登録</c:param>

    <c:param name="content">

        <div class="container mt-4">

            <h2 class="mb-4">学生新規登録</h2>

            <!-- 登録フォーム -->
            <form method="post">

                <div class="row border mx-1 mb-3 py-4 px-3 rounded bg-light">

                    <!-- 学生番号 -->
                    <div class="col-md-6 mb-3">
                        <label class="form-label">学生番号</label>
                        <input type="text" name="no" class="form-control"
                               value="${no}">
                    </div>

                    <!-- 氏名 -->
                    <div class="col-md-6 mb-3">
                        <label class="form-label">氏名</label>
                        <input type="text" name="name" class="form-control"
                               value="${name}">
                    </div>

                    <!-- 入学年度 -->
                    <div class="col-md-4 mb-3">
                        <label class="form-label">入学年度</label>
                        <select name="ent_year" class="form-select">
                            <option value="0">--------</option>
                            <c:forEach var="year" items="${ent_year_set}">
                                <option value="${year}"
                                    <c:if test="${ent_year == year}">selected</c:if>>
                                    ${year}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- クラス番号 -->
                    <div class="col-md-4 mb-3">
                        <label class="form-label">クラス</label>
                        <select name="class_num" class="form-select">
                            <option value="0">--------</option>
                            <c:forEach var="num" items="${class_num_set}">
                                <option value="${num}"
                                    <c:if test="${class_num == num}">selected</c:if>>
                                    ${num}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- 在学フラグ -->
                    <div class="col-md-4 mb-3">
                        <label class="form-label d-block">在学中</label>
                        <input type="checkbox" name="is_attend" value="t"
                               <c:if test="${is_attend == 't'}">checked</c:if>>
                        在学中
                    </div>

                    <!-- ボタン -->
                    <div class="col-md-12 mt-3 d-flex justify-content-between">
                        <a href="StudentList.action" class="btn btn-secondary">戻る</a>
                        <button class="btn btn-success">登録</button>
                    </div>

                </div>

            </form>

        </div>

    </c:param>
</c:import>
