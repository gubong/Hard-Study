<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file = "../commonheader.jsp" %>

<script>
	function goDiary(a,b){
		diary.friendCode.value = a;
		diary.name.value = b;
		diary.method="post";
		diary.action="diary";
		diary.submit();
	}
</script>

<form name="diary">
	<input type="hidden" name="name" value="">
    <input type="hidden" name="friendCode" value="">
    <input type="hidden" name="gubun" value="diary">
    <input type="hidden" name="apple" value="diary">
</form>

    <div class="sub-hero__body">
      <span class="eyebrow light-eyebrow"><i></i>MY FRIENDS</span>
      <h1>마음을 나누는<br><em>사람들이에요.</em></h1>
      <p class="lead">친구코드로 연결하면, 친구가 공개한 일기를 읽을 수 있어요.</p>
    </div>
  </section>

  <main class="section-width sub-main">
    <div class="friends-layout">

      <section aria-labelledby="fl-t">
        <div class="list-head">
          <h2 id="fl-t">친구 총 ${friends.size()} 명</h2>
          <p>이름을 누르면 공개된 일기를 볼 수 있어요.</p>
        </div>

        <!-- JSP: c:forEach 로 친구 목록 반복 -->
        <div class="friend-grid">
        <c:forEach var="dto" items="${friends}">
          <article class="friend">
            <a class="friend__link" href="javascript:goDiary('${dto.getFriendCode()}','${dto.getName()}')">
              <div class="friend__main"><span class="avatar" style="--bg:#dfe6d6" aria-hidden="true">${dto.getName().substring(0,1)}</span><div><h3>${dto.getName()}</h3><small>${dto.getRegDate()} 부터 친구</small></div></div>
              <div class="friend__stats"><span>공개 일기 <b>${dto.getOpenCnt()}편</b></span><span class="tag m-sun">최근 맑음</span></div>
            </a>
            <div class="friend__foot">
              <small>마지막 공개 ${dto.getLastDate()}</small>
              <form action="friend_delete.do" method="post"><input type="hidden" name="friendId" value="1"><button class="link-btn" type="submit">친구 삭제</button></form>
            </div>
          </article>
        </c:forEach>

        </div>
		
        <!-- JSP: 친구가 0명일 때만 hidden 을 빼서 보여주기 (위 friend-grid 는 숨김) -->
        <div class="empty" hidden >
          <h3>아직 친구가 없어요</h3>
          <p>친구에게 코드를 받아 오른쪽에 입력하면 이곳에 나타나요.</p>
        </div>
      </section>

      <div class="write-side">
        <section class="code-card" aria-labelledby="code-t">
          <p class="info-label">MY FRIEND CODE</p>
          <h3 id="code-t">내 고유코드</h3>
          <!-- JSP: 내 친구코드 출력. 복사 버튼은 나중에 JS(navigator.clipboard)로 연결, 지금은 코드를 누르면 전체 선택 -->
          <output class="code" tabindex="0">${myCode}</output>
          <p class="hint">고유코드를 친구에게 알려주세요. 이 코드로 나를 추가한 친구만, 내가 공개한 일기를 읽을 수 있어요.</p>
          <form action="friend_code_reset.do" method="post">
            <button class="btn btn--light" type="submit">코드 재발급</button>
          </form>
          <p class="hint" style="margin-top:14px">재발급하면 이전 코드로는 더 이상 추가할 수 없어요. 이미 추가된 친구는 그대로 유지돼요.</p>
        </section>

        <section class="side-card" aria-labelledby="add-t">
          <p class="info-label">ADD A FRIEND</p>
          <h3 id="add-t">친구 추가하기</h3>
          <p class="side-text">친구에게 받은 고유코드를 입력하면 친구 목록에 추가돼요.</p>
          <form action="friends" method="post">
            <div class="field">
            	<input type="hidden" name="myCode" value="${myCode}">
          		<input type="hidden" name="gubun" value="add">
	            <input id="fcode" name="friendCode" type="text" placeholder=" " maxlength="9" autocomplete="off" required>
	            <label for="fcode">친구코드</label>
            </div>
            <!-- JSP: 결과 메시지 (hidden 제거). 실패: 코드를 찾을 수 없어요 / 이미 추가한 친구예요 / 내 코드는 추가할 수 없어요 -->
            <p class="msg msg--err" role="alert" hidden>코드를 찾을 수 없어요. 다시 확인해 주세요.</p>
            <p class="msg msg--ok" role="status" hidden>하늘님을 친구로 추가했어요.</p>
            <button class="btn" type="submit">친구 추가</button>
          </form>
        </section>
      </div>

    </div>
  </main>

  <footer class="footer">
    <a href="index.html" class="logo footer-logo"><span class="logo-symbol">✳</span><span>moodnote<span class="logo-dot">.</span></span></a>
    <span class="footer-center">YOUR PRIVATE SPACE, YOUR OWN PACE.</span>
    <span class="copyright">© 2026 MOODNOTE</span>
  </footer>
</div>
</body>




</html>
