<%--
  Created by IntelliJ IDEA.
  User: heosinjae
  Date: 25. 1. 2.
  Time: 오후 4:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%@ include file="../includes/header.jsp"%>

<!-- Page Heading -->
<h1 class="h3 mb-2 text-gray-800">Modify</h1>
<p class="mb-4">DataTables is a third party plugin that is used to generate the demo table below.
    For more information about DataTables, please visit the <a target="_blank"
                                                               href="https://datatables.net">official DataTables documentation</a>.</p>

<!-- DataTales Example -->
<div class="card shadow mb-4">
    <div class="card-header py-3">
        <h6 class="m-0 font-weight-bold text-primary">Board Modify</h6>
    </div>
    <div class="card-body">
        <form id="actionForm" action="/board/modify" method="post" enctype="multipart/form-data">
            <div class="input-group input-group-lg mb-3">
                <div class="input-group-prepend">
                    <span class="input-group-text">Bno</span>
                </div>
                <input type="text" name="bno" class="form-control" value="<c:out value="${vo.bno}"/>" readonly/>
            </div>

            <div class="input-group input-group-lg mb-3">
                <div class="input-group-prepend">
                    <span class="input-group-text">Title</span>
                </div>
                <input type="text" name="title" class="form-control" value="<c:out value="${vo.title}"/>"/>
            </div>

            <div class="input-group input-group-lg mb-3">
                <div class="input-group-prepend">
                    <span class="input-group-text">Content</span>
                </div>
                <input type="text" name="content" class="form-control" value="<c:out value="${vo.content}"/>"/>
            </div>

            <div class="input-group input-group-lg mb-3">
                <div class="input-group-prepend">
                    <span class="input-group-text">Writer</span>
                </div>
                <input type="text" class="form-control" name="writer" value="<c:out value="${vo.writer}"/>" readonly/>
            </div>

            <div class="input-group input-group-lg mb-3">
                <div class="input-group-prepend">
                    <span class="input-group-text">RegDate</span>
                </div>
                <input type="text" class="form-control" value="<c:out value="${vo.regDate}"/>" readonly/>
            </div>

            <div class="form-group input-group input-group-lg mb-3">
                <div class="input-group-prepend">
                    <span class="input-group-text">File</span>
                </div>
                <input type="file" name="files" class="form-control" multiple/>
            </div>

            <div class="input-group input-group-lg">
                <div class="input-group input-group-lg">
                    <input type="button" class="btn btn-info btnList mr-1" value="LIST"/>
                    <button type="submit" class="btn btn-warning btnModify mr-1">MODIFY</button>
                    <button type="submit" class="btn btn-danger btnRemove">REMOVE</button>
                </div>
            </div>

            <div class="deleteImages"></div>
        </form>
    </div>

</div>

<div class="card">
    <div class="attachList d-flex">
        <c:if test="${vo.attachVOList != null && vo.attachVOList.size() > 0}">
            <c:forEach items="${vo.attachVOList}" var="attach">
                <c:if test="${attach.ano != null}">
                    <div class="d-flex flex-column m-1">
                        <img src="/files/s_${attach.fullName}" />
                        <button class="removeImgBtn btn btn-danger"
                                data-ano="${attach.ano}" data-fullname="${attach.fullName}">X</button>
                    </div>
                </c:if>
            </c:forEach>
        </c:if>
    </div>
</div>

<form id="listForm" method="get" action="/board/list">
    <input type="hidden" name="pageNum" value="${cri.pageNum}"/>
    <input type="hidden" name="amount" value="${cri.amount}"/>
    <c:if test="${cri.types != null && cri.keyword != null}">
        <c:forEach var="type" items="${cri.types}">
            <input type="hidden" name="types" value="${type}"/>
        </c:forEach>
        <input type="hidden" name="keyword" value="<c:out value="${cri.keyword}"/>"/>
    </c:if>
</form>

<%@include file="../includes/footer.jsp"%>

<script>

    const actionForm = document.querySelector("#actionForm");
    const listForm = document.querySelector("#listForm");

    document.querySelector(".btnList").addEventListener("click", (e) => {
        e.preventDefault();
        e.stopPropagation();

        listForm.submit();
        //window.location = "/board/list";
    }, false);

    document.querySelector(".btnModify").addEventListener("click", (e) => {
        e.preventDefault();
        e.stopPropagation();

        actionForm.action = `/board/modify/${vo.bno}`;
        actionForm.method = "post";

        actionForm.submit();
    }, false);

    document.querySelector(".btnRemove").addEventListener("click", (e) => {
        e.preventDefault();
        e.stopPropagation();

        const fileArr = document.querySelectorAll(".attachList button");

        let str = '';

        if(fileArr && fileArr.length > 0){
            for(const btn of fileArr){
                const ano = btn.getAttribute("data-ano");
                const fullName = btn.getAttribute("data-fullname");

                if(ano && fullName){

                    str += `<input type='hidden' name='anos' value='\${ano}'>`;
                    str += `<input type='hidden' name='fullNames' value='\${fullName}'>`

                }
            }

            document.querySelector(".deleteImages").innerHTML += str;
        }

        actionForm.action = `/board/remove/${vo.bno}`;
        actionForm.method = "post";

        actionForm.submit();
    }, false);

    document.querySelector(".attachList").addEventListener("click", e => {
        const target = e.target;

        if(target.tagName !== 'BUTTON'){
            return;
        }

        const ano = target.getAttribute("data-ano");
        const fullName = target.getAttribute("data-fullname");

        if(ano && fullName){
            let str = '';
            str += `<input type='hidden' name='anos' value='\${ano}'>`;
            str += `<input type='hidden' name='fullNames' value='\${fullName}'>`

            target.closest("div").remove();

            document.querySelector(".deleteImages").innerHTML += str;
        }

    }, false);

</script>

<%@include file="../includes/end.jsp"%>
