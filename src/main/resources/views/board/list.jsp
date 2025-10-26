<%--
  Created by IntelliJ IDEA.
  User: heosinjae
  Date: 25. 1. 2.
  Time: 오후 4:10
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<%@ include file="../includes/header.jsp"%>

<!-- Page Heading -->
<h1 class="h3 mb-2 text-gray-800">List</h1>
<p class="mb-4">DataTables is a third party plugin that is used to generate the demo table below.
    For more information about DataTables, please visit the <a target="_blank"
                                                               href="https://datatables.net">official DataTables documentation</a>.</p>

<!-- DataTales Example -->
<div class="card shadow mb-4">
    <div class="card-header py-3">
        <h6 class="m-0 font-weight-bold text-primary">Board List</h6>
        <sec:authorize access="isAuthenticated()">
            <div class="float-right">
                <button class="btn btn-info">Register</button>
            </div>
        </sec:authorize>
    </div>
    <div class="card-body">
        <div class="form-inline mb-1">
            <select name="typeSelect" class="form-control">
                <option value="" <c:if test="${cri.typeStr == ''}"> selected </c:if>>--</option>
                <option value="T" <c:if test="${cri.typeStr == 'T'}"> selected </c:if>>Title</option>
                <option value="C" <c:if test="${cri.typeStr == 'C'}"> selected </c:if>>Content</option>
                <option value="W" <c:if test="${cri.typeStr == 'W'}"> selected </c:if>>Writer</option>
                <option value="T|C" <c:if test="${cri.typeStr == 'T|C'}"> selected </c:if>>Title or Content</option>
                <option value="T|W" <c:if test="${cri.typeStr == 'T|W'}"> selected </c:if>>Title or Writer</option>
                <option value="C|W" <c:if test="${cri.typeStr == 'C|W'}"> selected </c:if>>Content or Writer</option>
                <option value="T|C|W" <c:if test="${cri.typeStr == 'T|C|W'}"> selected </c:if>>Title or Content or Writer</option>
            </select>
            <input type="text" name="keywordInput" class="form-control" value="<c:out value="${cri.keyword}"/>"/>
            <button class="btn btn-primary searchBtn">Search</button>
        </div>
        <div class="table-responsive">
            <form id="actionForm" method="get" action="/board/list">
                <input type="hidden" name="pageNum" value="${cri.pageNum}"/>
                <input type="hidden" name="amount" value="${cri.amount}"/>
                <c:if test="${cri.types != null && cri.keyword != null}">
                    <c:forEach var="type" items="${cri.types}">
                        <input type="hidden" name="types" value="${type}"/>
                    </c:forEach>
                    <input type="hidden" name="keyword" value="<c:out value="${cri.keyword}"/>"/>
                </c:if>
            </form>
            <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                <thead>
                    <tr>
                        <th>Bno</th>
                        <th>Title</th>
                        <th>Writer</th>
                        <th>RegDate</th>
                        <th>UpdateDate</th>
                    </tr>
                </thead>
                <tfoot>

                </tfoot>
                <tbody class="tbody">
                <c:forEach var="board" items="${list}">
                    <tr data-bno="${board.bno}">
                        <td><c:out value="${board.bno}"/></td>
                        <td><c:out value="${board.title}"/></td>
                        <td><c:out value="${board.writer}"/></td>
                        <td><c:out value="${board.regDate}"/></td>
                        <td><c:out value="${board.updateDate}"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            <ul class="pagination">
                <c:if test="${pageMaker.prev}">
                    <li class="page-item">
                        <a class="page-link" href="${pageMaker.startPage - 1}" tabindex="-1">Previous</a>
                    </li>
                </c:if>

                <c:forEach begin="${pageMaker.startPage}" end="${pageMaker.endPage}" var="num">
                    <li class="page-item ${cri.pageNum == num ? 'active' : ''}">
                        <a class="page-link" href="${num}">${num}</a>
                    </li>
                </c:forEach>

                <c:if test="${pageMaker.next}">
                    <li class="page-item">
                        <a class="page-link" href="${pageMaker.endPage + 1}" tabindex="-1">Next</a>
                    </li>
                </c:if>
            </ul>
        </div>
    </div>
</div>

<div id="myModal" class="modal" tabindex="-1" role="dialog">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Modal title</h5>
                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
            <div class="modal-body">
                <p>Modal body text goes here.</p>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary">Save changes</button>
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<%@include file="../includes/footer.jsp"%>

<script>
    const result = '${result}';

    const myModal = new bootstrap.Modal(document.getElementById('myModal'));

    console.log(myModal);

    if(result){
        myModal.show();
    }

    const actionForm = document.querySelector("#actionForm");

    document.querySelector(".tbody").addEventListener("click", (e) => {
        const target = e.target.closest("tr");
        const bno = target.dataset.bno;

        const before = document.querySelector("#clonedActionForm");

        if(before){
            before.remove();
        }

        const clonedActionForm = actionForm.cloneNode(true);
        clonedActionForm.setAttribute("action", `/board/read/\${bno}`);
        clonedActionForm.setAttribute("id", 'clonedActionForm');

        console.log(clonedActionForm);

        document.body.append(clonedActionForm);

        clonedActionForm.submit();

        //window.location = `/board/read/\${bno}`;
    }, false);

    document.querySelector(".pagination").addEventListener("click", function (e) {
        e.preventDefault();
        const target = e.target;

        const targetPage = target.getAttribute("href");

        actionForm.setAttribute("action", "/board/list");
        actionForm.querySelector("input[name='pageNum']").value = targetPage;

        actionForm.submit();
        //window.location = `/board/list?pageNum=\${targetPage}`;
    }, false)

    document.querySelector(".searchBtn").addEventListener("click", (e) => {
        e.preventDefault();
        e.stopPropagation();

        const selectObj = document.querySelector("select[name='typeSelect']");
        const selectValue = selectObj.options[selectObj.selectedIndex].value;

        const arr = selectValue.split("|");

        let str = '';
        str = `<input type='hidden' name='pageNum' value='1'>`;
        str += `<input type='hidden' name='amount' value='${cri.amount}'>`;

        if(arr && arr.length > 0){
            for(const type of arr){
                str += `<input type='hidden' name='types' value='\${type}'>`
            }
        }

        const keywordValue = document.querySelector("input[name='keywordInput']").value;
        str += `<input type='hidden' name='keyword' value='\${keywordValue}'>`;
        actionForm.innerHTML = str;

        actionForm.submit();
    }, false);

</script>

<%@include file="../includes/end.jsp"%>