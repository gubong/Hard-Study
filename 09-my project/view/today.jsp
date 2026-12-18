<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file = "../commonheader.jsp" %>

    <div class="sub-hero__body">
      <span class="eyebrow light-eyebrow"><i></i>TODAY'S ENTRY</span>
      <h1>오늘의 마음을<br><em>그대로 남겨보세요.</em></h1>
      <p class="lead">잘 정리된 문장이 아니어도 괜찮아요. 지금 떠오르는 생각부터 시작해요.</p>
    </div>
  </section>

  <main class="section-width sub-main">
    <div class="write-layout">

      <!-- JSP: action을 서블릿 주소로, name 값은 DB 컬럼에 맞게 수정 -->
      <form class="write-form" action="diary" method="post">
      	<input type="hidden" name="gubun" value="save">
        <p class="write-date"><strong>${day}</strong>오늘의 일기</p>

        <fieldset class="moods-wrap" style="border:0;padding:0;margin:0;min-width:0">
          <legend class="field-label">지금 마음의 날씨는?</legend>
          <div class="moods">
            <label><input type="radio" name="mood" value="sun" checked><span class="m-sun">맑음</span></label>
            <label><input type="radio" name="mood" value="cloud"><span class="m-cloud">흐림</span></label>
            <label><input type="radio" name="mood" value="leaf"><span class="m-leaf">평온</span></label>
            <label><input type="radio" name="mood" value="rain"><span class="m-rain">차분</span></label>
          </div>
        </fieldset>

        <div>
          <label class="sr" for="title">제목</label>
          <input class="title-input" id="title" name="title" type="text" placeholder="오늘의 제목을 적어보세요" maxlength="60">
        </div>

        <div>
          <label class="field-label" for="content">오늘의 이야기</label>
          <textarea class="paper" id="content" name="content" rows="12" placeholder="오늘은 어떤 하루였나요? 떠오르는 대로 편하게 적어보세요." required></textarea>
        </div>

        <fieldset class="choice-wrap">
          <legend class="field-label">공개 설정</legend>
          <div class="choices">
            <label><input type="radio" name="visibility" value="N" checked><span><b>나만 보기</b><small>비공개로 저장돼요. 기본값이에요.</small></span></label>
            <label><input type="radio" name="visibility" value="Y"><span><b>친구에게 공개</b><small>나를 친구로 추가한 사람이 읽을 수 있어요.</small></span></label>
          </div>
        </fieldset>

        <div class="write-actions">
          <p>저장하면 AI가 감정을 분석해 드려요.</p>
          <div>
            <button class="btn btn--ghost" type="button">임시 저장</button>
            <button class="btn" type="submit">저장하고 분석 받기</button>
          </div>
        </div>
      </form>

      <aside class="write-side">
        <section class="side-card" aria-labelledby="ai-title">
          <p class="info-label">AI EMOTION ANALYSIS</p>
          <h3 id="ai-title">AI 감정 분석</h3>
          <div class="ai-empty">
            <div class="mini-sun" aria-hidden="true"></div>
            <p>일기를 저장하면 긍정·부정 비율과 오늘의 위로 한마디를 건네드려요.</p>
          </div>
          <div class="ai-bars" aria-hidden="true">
            <div>긍정<span></span><b>–</b></div>
            <div>부정<span></span><b>–</b></div>
          </div>
        </section>

        <section class="side-card side-card--tint" aria-labelledby="tip-title">
          <p class="info-label">WRITING PROMPTS</p>
          <h3 id="tip-title">무엇부터 쓸지 막막하다면</h3>
          <ul class="prompts">
            <li>오늘 가장 오래 머문 생각은 무엇이었나요?</li>
            <li>하루 중 마음이 가장 편안했던 순간은 언제였나요?</li>
            <li>내일의 나에게 건네고 싶은 한마디를 적어보세요.</li>
          </ul>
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
