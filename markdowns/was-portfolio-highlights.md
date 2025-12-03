# Web Application Server (Java)

> 학습용이 아닌 **실서비스 수준의 구조**를 목표로 HTTP 스택을 끝단까지 직접 구현한 개인 프로젝트입니다. 단순히 동작만 확인하는 대신, 성능·확장성·유지보수를 고려해 각 모듈을 설계했고 아래 항목은 그중 포트폴리오에 강조하고 싶은 핵심 성과입니다.

## 1. 폭주 트래픽에 대비한 커스텀 스레드풀 설계
- 문제 의식: 기본 `Executors.newFixedThreadPool`은 대기열 제어가 불가능해 급증한 연결에서 OOM 위험이 있었습니다.
- 해결: 큐 길이와 거절 정책을 직접 튜닝해 **10 → 200 스레드 자동 확장 + 대기열 100** 전략으로 구성했습니다.
- 결과: 부하 테스트에서 초당 1,000 req 수준까지 안정적으로 처리, 미처리 요청은 명시적으로 거절해 복구 시간을 단축했습니다.
```java
ExecutorService executor = CustomExecutors.newCustomThreadPool(10, 200, 100);
while ((socket = listenSocket.accept()) != null) {
    executor.submit(new RequestHandler(socket));
}
```

## 2. HTTP/1.1 파이프라인 직접 구현
- 목표: 라이브러리에 의존하지 않고 프로토콜 이해도를 높이며, 추후 기능 확장(필터링, 로깅)을 염두에 둔 구조화.
- 구현: 요청 라인 → 헤더 → 바디를 순차 파싱하고, `HttpRequestLine/HttpHeader/HttpBody` DTO로 분리했습니다.
- 효과: POST 폼(`x-www-form-urlencoded`)과 파일 업로드(`multipart/form-data`) 모두 대응 가능하며, 디버깅/테스트에 필요한 훅을 쉽게 추가할 수 있습니다.
```java
String startLine = readLine(stream);
Map<String, String> headers = parseHeaders(stream);
byte[] body = readBody(stream, headers.get("content-length"));
return new HttpRequest(new HttpRequestLine(startLine), new HttpHeader(headers), new HttpBody(body, body.length));
```

## 3. 세션 기반 라우팅 & 인증 플로우
- 컨셉: 스프링 없이도 MVC 아키텍처에 가까운 흐름을 구축하고자 세션 스토어, 라우터, 서비스 레이어를 분리했습니다.
- 구현: `CookieUtils`로 `sid` 추출 → `SessionStore`에서 사용자 조회 → 라우터가 URL별 서비스 실행 → 응답 단계에서 `Set-Cookie` 제어.
- 가치: 로그인/로그아웃, 글쓰기 등 보호 기능이 모든 서비스에서 재사용 가능해졌고, 동시 요청에서도 세션 일관성이 보장됩니다.
```java
String sid = CookieUtils.getCookieValue(request.getHttpHeader().getCookie(), "sid").orElse(null);
Service service = routeMap.getOrDefault(path, notFoundService);
HttpResponse response = service.process(request, sid);
responseSender.send(out, response);
```

## 4. 템플릿 엔진으로 사용자 경험 강화
- 문제: 정적 HTML만으로는 로그인 상태, 게시글/댓글 데이터를 표현할 수 없었습니다.
- 해결: 경량 템플릿 엔진을 만들어 세션 기반 헤더와 게시글 모델을 HTML에 주입하도록 했습니다.
- 성과: 별도 프레임워크 없이도 동적 페이지 구성이 가능해졌고, 추후 Thymeleaf 등으로 교체해도 인터페이스를 유지할 수 있게 설계했습니다.
```java
byte[] body = Files.readAllBytes(templatePath);
body = DynamicHeader.create(body, sessionId);
if (model != null) body = DynamicPostBody.create(body, model);
return HttpResponseFactory.forward(templatePath, body);
```

## 5. Multipart 업로드 파서로 글쓰기 기능 완성
- 니즈: 이미지 첨부 게시글을 지원하려면 multipart 파싱이 필수였습니다.
- 구현: boundary를 직접 탐색하며 헤더/바디를 분리하는 파서를 작성, 텍스트와 파일 파트를 안전하게 분리했습니다.
- 결과: 업로드 파일과 본문을 세션 사용자에게 매칭해 인메모리 DB에 저장, 이후 확장 시 DAO 교체만으로 대응 가능하도록 구성했습니다.
```java
List<Part> parts = httpBody.parseMultiPartForm(boundary);
Article article = new Article(user.getUserId(), user.getName(), new String(findPart(parts, "content").getContent()),
    findPart(parts, "file").getContent());
Database.addArticle(article);
```

---
### 프로젝트 회고 요약
- **핵심 역량**: Java 네트워킹, 동시성 제어, HTTP 프로토콜, 세션 관리, 템플릿 렌더링.
- **성과**: 프레임워크 없이도 풀스택 서버 사이드를 재현하며, 핵심 모듈을 직접 설계/구현/테스트한 경험을 확보했습니다.
- **향후 계획**: 인메모리 DB를 외부 스토리지로 교체하고, 필터/인터셉터 같은 미들웨어 레이어를 추가해 실서비스 수준으로 고도화 예정입니다.
