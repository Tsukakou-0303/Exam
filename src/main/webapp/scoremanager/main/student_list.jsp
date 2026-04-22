<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!-- エラー表示 -->
<c:if test="${not empty errors.f1}">
    <div class="alert alert-danger text-center m-3">
        ${errors.f1}
    </div>
</c:if>

<c:import url="/common/base.jsp">
    <c:param name="title">学生管理</c:param>

    <c:param name="content">

        <div class="container-fluid mt-4">

            <h2 class="mb-4">学生管理</h2>

            <!-- 絞り込みフォーム -->
            <form method="get">
                <div class="row border mx-1 mb-3 py-3 px-2 align-items-end rounded bg-light">

                    <div class="col-md-3">
                        <label class="form-label">入学年度</label>
                        <select class="form-select" name="f1">
                            <option value="0">--------</option>
                            <c:forEach var="year" items="${ent_year_set}">
                                <option value="${year}" <c:if test="${year == f1}">selected</c:if>>${year}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="col-md-3">
                        <label class="form-label">クラス</label>
                        <select class="form-select" name="f2">
                            <option value="0">--------</option>
                            <c:forEach var="num" items="${class_num_set}">
                                <option value="${num}" <c:if test="${num == f2}">selected</c:if>>${num}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="col-md-2">
                        <div class="form-check mt-4">
                            <input class="form-check-input" type="checkbox" name="f3" value="t"
                                   <c:if test="${f3 == 't'}">checked</c:if>>
                            <label class="form-check-label">在学中</label>
                        </div>
                    </div>

                    <div class="col-md-2">
                        <button class="btn btn-primary w-100">絞込み</button>
                    </div>

                    <div class="col-md-2">
                        <a href="StudentCreate.action" class="btn btn-success w-100">新規登録</a>
                    </div>

                </div>
            </form>

            <!-- 検索結果 -->
            <c:choose>

                <c:when test="${students.size() > 0}">
                    <div class="mb-2">検索結果：${students.size()} 件</div>

                    <table class="table table-striped table-hover">
                        <thead class="table-secondary">
                            <tr>
                                <th>入学年度</th>
                                <th>学生番号</th>
                                <th>氏名</th>
                                <th>クラス</th>
                                <th class="text-center">在学中</th>
                                <th></th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:forEach var="student" items="${students}">
                                <tr>
                                    <td>${student.entYear}</td>
                                    <td>${student.no}</td>
                                    <td>${student.name}</td>
                                    <td>${student.classNum}</td>
                                    <td class="text-center">
                                        <c:choose>
                                            <c:when test="${student.isAttend()}">○</c:when>
                                            <c:otherwise>×</c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <a href="StudentUpdate.action?no=${student.no}" class="btn btn-sm btn-outline-primary">
                                            変更
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>

                <c:otherwise>
                    <div class="alert alert-warning text-center">
                        絞り込み条件に該当する学生情報がありません
                    </div>
                </c:otherwise>

            </c:choose>

        </div>

    </c:param>
</c:import>
