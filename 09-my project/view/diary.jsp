<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file = "../commonheader.jsp" %>
    <div class="sub-hero__body">
      <span class="eyebrow light-eyebrow"><i></i>MY JOURNAL</span>
      <h1>지나온 마음을<br><em>다시 펼쳐보세요.</em></h1>
      <p class="lead">그동안 남긴 일기를 날짜와 기분별로 모아봤어요.</p>
    </div>
  </section>

  <main class="section-width sub-main">

    <div class="toolbar">
      <div class="month-nav">
<a href="javascript:void(0)" class="round" aria-label="이전 달" onclick="go('ym','${prevYm}')">‹</a>
<h2>${ymText}</h2>
<c:choose>
  <c:when test="${hasNext}">
    <a href="javascript:void(0)" class="round" aria-label="다음 달" onclick="go('ym','${nextYm}')">›</a>
  </c:when>
  <c:otherwise>
    <span class="round" aria-disabled="true" aria-label="다음 달 없음">›</span>
  </c:otherwise>
</c:choose>
        <c:if test="${not empty name}">
        	<h2>${name} 님의 일기</h2>
        </c:if>
        <c:if test="${empty name}">
        	<h2>${sessionName} 님의 일기</h2>
        </c:if>   
      </div>
      <div class="chips" role="group" aria-label="기분별 보기">
        <a href="#all" class="chip is-on" aria-current="true">전체 <small>${total}</small></a>
        <a href="#sun" class="chip"><i class="dot m-sun"></i>맑음 <small>${moodCnt['SUN']}</small></a>
        <a href="#cloud" class="chip"><i class="dot m-cloud"></i>흐림 <small>${moodCnt['CLOUD']}</small></a>
        <a href="#leaf" class="chip"><i class="dot m-leaf"></i>평온 <small>${moodCnt['LEAF']}</small></a>
        <a href="#rain" class="chip"><i class="dot m-rain"></i>차분 <small>${moodCnt['RAIN']}</small></a>
      </div>
      <form class="search" role="search" action="diary" method="post">
      	<input type="hidden" name ="gubun" value="diary">
        <label class="sr" for="q">일기 검색</label>
        <input id="q" name="search" type="search" placeholder="제목·내용 검색">
        <button type="submit">검색</button>
      </form>
    </div>

    <!-- JSP: c:forEach 로 일기 반복 / 카드 클릭 → 일기 상세 페이지 -->
    
    <div class="entry-grid">
	    <c:forEach var="dto" items="${arr}">
	      <a class="entry" id="d-2026-11-11" href="diary?gubun=view&date=${dto.getDiaryDate()}&friendCode=${friendCode}">
	        <div class="entry__top">
	          <div class="entry__date"><strong>${dto.getNo()}</strong><span>${dto.getDiaryDate()}</span></div>
	          <div class="entry__side">
	          	<span class="tag ${dto.getMoodCss()}">${dto.getMoodName()}</span>
	          	<c:if test="${dto.isOpen() eq 'true'}">
	          		<span class="vis">친구공개</span>
	          	</c:if>
	          	<c:if test="${!dto.isOpen() eq 'true'}">
	          		<span class="vis vis--priv">친구 비공개</span>
	          	</c:if>	          	
	          </div>
	        </div>
	        <h3>${dto.getTitle()}</h3>
	        <p>${dto.getContent()}</p>
	        <div class="entry__ratio" aria-label="긍정 78퍼센트"><span><i style="--p:${dto.getScore()}%"></i></span>긍정 ${dto.getScore()}%</div>
	      </a>
	     </c:forEach>
    </div>
    
    
    
<c:if test="${totalPages > 1}">
  <nav class="pager" aria-label="페이지 이동">
    <c:if test="${page > 1}">
      <a href="javascript:void(0)" aria-label="이전 페이지" onclick="go('page', ${page - 1})">‹</a>
    </c:if>

    <c:forEach var="p" begin="${pageStart}" end="${pageEnd}">
      <a href="javascript:void(0)" <c:if test="${p == page}">aria-current="page"</c:if> onclick="go('page', ${p})">${p}</a>
    </c:forEach>

    <c:if test="${page < totalPages}">
      <a href="javascript:void(0)" aria-label="다음 페이지" onclick="go('page', ${page + 1})">›</a>
    </c:if>
  </nav>
</c:if>


<form id="f" action="diary" method="post">
  <input type="hidden" name="gubun" value="diary">
  <input type="hidden" name="friendCode" value="<c:out value='${isMine ? "" : friendCode}'/>">
  <input type="hidden" name="name" value="<c:out value='${name}'/>">
  <input type="hidden" name="ym" value="${ym}">
  <input type="hidden" name="mood" value="${mood}">
  <input type="hidden" name="page" value="${page}">
  <input type="hidden" name="search" value="<c:out value='${search}'/>">
</form>

<script>
  function go(name, value) {
    var f = document.getElementById('f');
    f.elements[name].value = value;
    if (name !== 'page') f.elements['page'].value = 1;   // 달·감정·검색을 바꾸면 1페이지로
    f.submit();
  }
</script>







  </main>

  <footer class="footer">
    <a href="index.html" class="logo footer-logo"><span class="logo-symbol">✳</span><span>moodnote<span class="logo-dot">.</span></span></a>
    <span class="footer-center">YOUR PRIVATE SPACE, YOUR OWN PACE.</span>
    <span class="copyright">© 2026 MOODNOTE</span>
  </footer>
</div>
</body>
</html>
    