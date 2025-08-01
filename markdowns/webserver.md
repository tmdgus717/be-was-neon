# webserver 패키지 구현 및 분석
```java
// 서버소켓을 생성한다. 웹서버는 기본적으로 8080번 포트를 사용한다.
try (ServerSocket listenSocket = new ServerSocket(port)) {
    logger.info("Web Application Server started {} port.", port);

    // 클라이언트가 연결될때까지 대기한다.
    Socket connection;
    while ((connection = listenSocket.accept()) != null) {
        Executor executor = Executors.newCachedThreadPool();
        executor.execute(new RequestHandler(connection));
    }
}
```

ServerSocket을 열고, 지정된 포트에서 클라이언트 요청을 수신 대기.

try-with-resources 문법 사용 → 서버 소켓은 프로그램 종료 시 자동으로 닫힘.

listenSocket.accept()가 호출될 때마다 새로운 클라이언트와 연결된 Socket이 생성됨.

각 연결은 RequestHandler라는 별도 쓰레드에서 처리하도록 실행.


