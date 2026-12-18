<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file = "../commonheader.jsp" %>
    <div class="sub-hero__body">
      <span class="eyebrow light-eyebrow"><i></i>EMOTION REPORT</span>
      <h1>마음이 걸어온 길을<br><em>한눈에 살펴봐요.</em></h1>
      <p class="lead">한 달 동안의 감정 흐름을 AI가 정리했어요.</p>
    </div>
  </section>

  <main class="section-width sub-main">

    <div class="month-bar">
      <div class="month-nav">
        <a href="#prev-month" class="round" aria-label="이전 달">‹</a>
        <h2>2026년 11월</h2>
        <a href="#next-month" class="round" aria-label="다음 달">›</a>
      </div>
      <a href="diary.html" class="link-line">이달의 일기 보기</a>
    </div>

    <!-- JSP: 월별 통계 값 바인딩 (긍정 평균, 기록일, 최다 기분, 연속 기록) -->
    <section class="stats" aria-label="이달의 요약">
      <div class="stat"><small>긍정 평균</small><strong>65<span>%</span></strong><p>지난달보다 12% 높아졌어요</p></div>
      <div class="stat"><small>기록한 날</small><strong>10<span>일</span></strong><p>11일 중 10일을 남겼어요</p></div>
      <div class="stat"><small>가장 많았던 날씨</small><strong>맑음</strong><p>4일, 전체의 40%</p></div>
      <div class="stat"><small>연속 기록</small><strong>7<span>일</span></strong><p>5일부터 매일 이어가는 중</p></div>
    </section>

    <div class="report-grid">
      <section class="panel" aria-labelledby="flow-t">
        <div class="panel__head">
          <div><p class="info-label">EMOTION FLOW</p><h3 id="flow-t">일별 감정 흐름</h3></div>
          <div class="legend-row"><span class="m-sun">맑음</span><span class="m-cloud">흐림</span><span class="m-leaf">평온</span><span class="m-rain">차분</span></div>
        </div>
        <svg class="flow-chart" viewBox="0 0 900 300" role="img" aria-label="11월 일별 긍정 감정 점수 그래프. 10일 기록, 평균 65퍼센트">
            <defs><linearGradient id="fa" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#8fa588" stop-opacity=".4"/><stop offset="1" stop-color="#8fa588" stop-opacity="0"/></linearGradient></defs>
            <rect class="future" x="340.1" y="20" width="539.9" height="240"/>
            <line class="g" x1="56" x2="880" y1="260.0" y2="260.0"/><text x="42" y="264.0" text-anchor="end">0</text><line class="g" x1="56" x2="880" y1="200.0" y2="200.0"/><text x="42" y="204.0" text-anchor="end">25</text><line class="g" x1="56" x2="880" y1="140.0" y2="140.0"/><text x="42" y="144.0" text-anchor="end">50</text><line class="g" x1="56" x2="880" y1="80.0" y2="80.0"/><text x="42" y="84.0" text-anchor="end">75</text><line class="g" x1="56" x2="880" y1="20.0" y2="20.0"/><text x="42" y="24.0" text-anchor="end">100</text>
            <path d="M56.0,92.0 C60.7,93.6 74.9,103.6 84.4,101.6 C93.9,99.6 98.6,86.4 112.8,80.0 C127.0,73.6 155.4,52.0 169.7,63.2 C183.9,74.4 188.6,142.0 198.1,147.2 C207.5,152.4 217.0,92.4 226.5,94.4 C236.0,96.4 245.4,160.0 254.9,159.2 C264.4,158.4 273.8,94.4 283.3,89.6 C292.8,84.8 302.3,133.2 311.7,130.4 C321.2,127.6 335.4,82.4 340.1,72.8 L340.1,260 L56.0,260 Z" fill="url(#fa)"/>
            <line class="now" x1="340.1" x2="340.1" y1="20" y2="260"/><text x="340.1" y="12" text-anchor="middle">오늘</text>
            <path class="line" d="M56.0,92.0 C60.7,93.6 74.9,103.6 84.4,101.6 C93.9,99.6 98.6,86.4 112.8,80.0 C127.0,73.6 155.4,52.0 169.7,63.2 C183.9,74.4 188.6,142.0 198.1,147.2 C207.5,152.4 217.0,92.4 226.5,94.4 C236.0,96.4 245.4,160.0 254.9,159.2 C264.4,158.4 273.8,94.4 283.3,89.6 C292.8,84.8 302.3,133.2 311.7,130.4 C321.2,127.6 335.4,82.4 340.1,72.8"/>
            <circle class="m-sun" cx="56.0" cy="92.0" r="6.5"/><circle class="m-leaf" cx="84.4" cy="101.6" r="6.5"/><circle class="m-sun" cx="112.8" cy="80.0" r="6.5"/><circle class="m-sun" cx="169.7" cy="63.2" r="6.5"/><circle class="m-cloud" cx="198.1" cy="147.2" r="6.5"/><circle class="m-leaf" cx="226.5" cy="94.4" r="6.5"/><circle class="m-rain" cx="254.9" cy="159.2" r="6.5"/><circle class="m-leaf" cx="283.3" cy="89.6" r="6.5"/><circle class="m-cloud" cx="311.7" cy="130.4" r="6.5"/><circle class="m-sun" cx="340.1" cy="72.8" r="6.5"/>
            <text x="56.0" y="288" text-anchor="middle">1일</text><text x="169.7" y="288" text-anchor="middle">5일</text><text x="311.7" y="288" text-anchor="middle">10일</text><text x="453.8" y="288" text-anchor="middle">15일</text><text x="595.9" y="288" text-anchor="middle">20일</text><text x="737.9" y="288" text-anchor="middle">25일</text><text x="880.0" y="288" text-anchor="middle">30일</text>
          </svg>
      </section>

      <section class="panel" aria-labelledby="dist-t">
        <div class="panel__head"><div><p class="info-label">MOOD WEATHER</p><h3 id="dist-t">날씨별 비율</h3></div></div>
        <div class="bars">
            <div class="bar-row m-sun"><span>맑음</span><div class="track"><i style="--p:40%"></i></div><b>4일</b></div>
            <div class="bar-row m-leaf"><span>평온</span><div class="track"><i style="--p:30%"></i></div><b>3일</b></div>
            <div class="bar-row m-cloud"><span>흐림</span><div class="track"><i style="--p:20%"></i></div><b>2일</b></div>
            <div class="bar-row m-rain"><span>차분</span><div class="track"><i style="--p:10%"></i></div><b>1일</b></div>
        </div>
        <p class="bars-note">맑은 날이 가장 많았고, 흐린 날 다음에는 대부분 다시 평온을 되찾았어요.</p>
      </section>
    </div>

    <div class="report-grid">
      <section class="ai-summary" aria-labelledby="sum-t">
        <p class="info-label" style="color:rgba(255,255,255,.7)">AI MONTHLY NOTE</p>
        <blockquote id="sum-t">월초의 잔잔함에서 시작해, 중순으로 갈수록 기대와 설렘이 조금씩 커지고 있어요. 지치는 날도 있었지만, 다음 날이면 다시 돌아오는 힘이 보여요.</blockquote>
        <p>AI가 이번 달 일기 10편을 읽고 남긴 말</p>
      </section>

      <section class="panel" aria-labelledby="kw-t">
        <div class="panel__head"><div><p class="info-label">KEYWORDS</p><h3 id="kw-t">자주 나온 말</h3></div></div>
        <div class="keywords">
          <span class="k3">설렘</span><span class="k2">산책</span><span class="k2">기다림</span><span class="k1">휴식</span><span class="k1">안도</span><span class="k2">시작</span><span class="k1">정리</span>
        </div>
      </section>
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
    