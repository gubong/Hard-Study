<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file = "../commonheader.jsp" %>

    <div class="sub-hero__body">
      <span class="eyebrow light-eyebrow"><i></i>diary</span>
      <h1>${dto.getTitle()}</h1>
      <p class="lead">${dto.getDiaryDate()}일에 남긴 일기</p>
    </div>
  </section>

  <main class="section-width sub-main">

    <!-- JSP: 본인 일기이거나, (공개 Y + 삭제 안 됨 + 친구 관계)일 때만 보여주기. 아니면 접근 불가 안내 -->
    <div class="view-layout">

      <article>
        <!-- JSP: 본인 일기일 때만 hidden 제거 -->
        <c:if test=""></c:if>
        <div class="owner-actions"  hidden>
          <a class="btn btn--ghost" href="today.html?no=10">수정</a>
          <button class="btn btn--ghost" type="button">공개 설정 변경</button>
          <button class="btn btn--ghost" type="button">삭제</button>
        </div>

        <div class="view-meta">
          <span>${dto.getDiaryDate()}</span>
          <span class="tag m-sun">${dto.getMoodName()}</span>
          <span class="vis">친구에게 공개</span>
        </div>

        <div class="view-body">
          <p>
          	${dto.getContent()}
          </p>
        </div>

        <nav class="view-nav" aria-label="일기 이동">
          <a href="diary-view.html?id=1&no=07"><small>이전 일기</small><strong>오래된 친구와 나눈 긴 통화</strong></a>
          <a href="javascript:history.back()"><small>목록으로</small><strong>하늘님의 공개 일기</strong></a>
        </nav>
      </article>

      <aside class="write-side">
        <section class="side-card" aria-labelledby="sc-t">
          <p class="info-label">AI EMOTION ANALYSIS</p>
          <h3 id="sc-t">AI 감정 분석</h3>
          <div class="score">
            <div><strong>${dto.getScore() }<span>%</span></strong><small>긍정</small></div>
            <div class="neg"><strong>${dto.getNegScore()}<span>%</span></strong><small>부정</small></div>
          </div>
          <div class="score-bar" role="img" aria-label="긍정 85퍼센트, 부정 15퍼센트"><i style="width:${dto.getScore()}%;background:var(--sage)"></i><i style="flex:1;background:#d3aa9d"></i></div>
        </section>

        <section class="ai-summary" aria-labelledby="cm-t">
          <p class="info-label" style="color:rgba(255,255,255,.7)">A LITTLE COMFORT</p>
          <blockquote id="cm-t"></blockquote>${dto.getComfort()}
          <p>AI가 이 일기를 읽고 남긴 말</p>
        </section>
      </aside>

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
    