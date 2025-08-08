# webserver 패키지 구현 및 분석
## WebServer 클래스

```java
// 서버소켓을 생성한다. 웹서버는 기본적으로 8080번 포트를 사용한다.
try (ServerSocket listenSocket = new ServerSocket(port)) {
    logger.info("Web Application Server started {} port.", port);
    
    // 클라이언트가 연결될때까지 대기한다.
    Socket connection;
    while ((connection = listenSocket.accept()) != null) {
    executorService.execute(new RequestHandler(connection));
}
```

ServerSocket을 열고, 지정된 포트에서 클라이언트 요청을 수신 대기

try-with-resources 문법 사용 → 서버 소켓은 프로그램 종료 시 자동으로 닫힘

listenSocket.accept()가 호출될 때마다 새로운 클라이언트와 연결된 Socket이 생성됨

각 연결은 RequestHandler라는 별도 쓰레드에서 처리하도록 실행

## 리팩토링
**Executor 프레임 워크를 사용**
  - java.util.concurrent 패키지에대해 학습하고 Thread 기반에서 Concurrent 패키지를 사용하도록 변경하는 요구사항 존재
  - 스레드를 집적 사용할 때의 문제점
    - 스레드 생성 비용으로 인한 성능 문제
    - 스레드 관리 문제
    - Runnable 인터페이스의 불편함

### 스레드 생성 비용으로 인한 성능 문제
1. 메모리 할당 : 각 스레드는 자신만의 호출 스택(call stack) 을 가지고 있어야 한다. (호출 스택은 스레드가 실행되는 동안 사용하는 메모리 공간)
2. 운영 체제 자원 사용 : 스레드를 생성하는 작업은 운영체제 커널 수준에서 이루어진다. 시스템 콜(system call) 을 통해 처리 - CPU와 메모리 리소스 소모
3. 운영체제 스케줄러 설정 : 새로운 스레드가 생성되면 운영체제의 스케줄러는 스레드를 관리하고 실행 순서를 조정해야한다
4. 스레드 하나는 보통 1MB 이상의 메모리를 사용한다

스레드를 생성하는 작업은 상대적으로 무겁다. 자바 객체를 생성하는 것과는 비교불가 -> 작업 하나를 수행할 때 마다 스레드를 생성하고 실행한다면, 스레드의 생성
비용 때문에, 이미 많은 시간이 소모된다

해결 방법
- 생성한 스레드를 재사용하는 방법 : 스레드를 재사용하면 처음 생성할 때를 제외하고는 생성을 위한 시간이 들지 않는다

### 스레드 관리 문제
1. 서버의 CPU, 메모리 자원은 한정되어 있기 때문에 스레드는 무한하게 만들 수 없다
2. 평소에 100개의 스레드면 충분했는데 10000개의 스레드가 필요한 상황이 된다면 CPU, 메모리 자원이 버티지 못한다
   - 최대 스레드의 수 까지만 스레드를 생성할 수 있게 관리해야 한다
3. 안전한 종료를 위해서 스레드가 어딘가에 관리가 되어야한다

### Runnable 인터페이스의 불편함
- Runnable 인터페이스는 반환 값이 없다
  - run() 메서드는 반환 값을 가지지 않는다. 스레드가 실행한 결과를 멤버 변수에 넣어두고 
  - join() 등을 사용해서 스레드가 종료되길 기다린 다음 멤버 변수에 보관한 값을 받아야한다
- 예외처리 : run() 메서드는 체크 예외를 던질 수 없다

### 해결 방안
스레드를 생성하고 관리하는 풀 (Pool) 이 필요하다
- 스레드를 관리하는 스레드 풀에 스레드를 미리 필요한 만큼 만들어둔다
- 작업 요청이 오면 스레드 풀에서 이미 만들어진 스레드를 조회하고 작업을 처리한다
- 작업을 완료한 스레드는 종료하는게 아니라, 다시 스레드 풀에 반납한다. (스레드 재사용)
- 스레드 풀을 구현하는건 생각보다 어렵다. (waiting -> runnable 상태 관리, 생산자 소비자 문제)
- 자바가 제공하는 Executor 프레임 워크를 통해 스레드 풀, 스레드 관리, Runnable 의 문제점과 생산자 소비자 문제까지 해결해주는 도구

```java
public interface Executor {
    void execute(Runnable command);
}
```
#### ExecutorService 인터페이스
- Executor 인터페이스를 확장해서 작업 제출과 제어 기능을 추가로 제공
- 주요 메소드로는 submit(), close()
- 기본 구현체는 ThreadPoolExecutor : ThreadPoolExecutor(ExecutorService) 는 2가지 요소로 구성됨
  - 스레드 풀 : 스레드를 관리
  - BlockingQueue : 작업을 보관, 생상잔 소비자 문제를 해결하기 위해 단순 큐가 아닌, BlockingQueue를 사용한다
- 생산자 : execute(작업)을 호출하면 내부에서 BlockingQueue에 작업을 보관한다. main 스레드가 생산자가 된다
- 소비자 : 스레드 풀에 있는 스레드가 소비자. 소비자 중 하나가 BlockingQueue에 들어있는 작업을 받아서 처리

#### ThreadPoolExecutor 생성자
- corePoolSize : 스레드 풀에서 관리되는 기본 스레드의 수
- maximumPoolSize : 스레드 풀에서 관리되는 최대 스레드 수
- keepAliveTime, TimeUnit unit : 기본 스레드 수를 초과해서 만들어진 스레드가 생존할 수 있는 대기 시간. 시간동안 처리할 작업이 없다면 초과 스레드는 제거 
- BlockingQueue workQueue : 작업을 보관할 블로킹 큐

#### 기존의 코드
```java
// 서버소켓을 생성한다. 웹서버는 기본적으로 8080번 포트를 사용한다.
try (ServerSocket listenSocket = new ServerSocket(port)) {
    logger.info("Web Application Server started {} port.", port);

    // 클라이언트가 연결될때까지 대기한다.
    Socket connection;
    while ((connection = listenSocket.accept()) != null) {
        Thread thread = new Thread(new RequestHandler(connection));
        thread.start();
    }
}
```

#### 개선한 코드
```java
// 서버소켓을 생성한다. 웹서버는 기본적으로 8080번 포트를 사용한다.
try (ServerSocket listenSocket = new ServerSocket(port)) {
    logger.info("Web Application Server started {} port.", port);
    
    // 클라이언트가 연결될때까지 대기한다.
    Socket connection;
    while ((connection = listenSocket.accept()) != null) {
    executorService.execute(new RequestHandler(connection));
}
```

#### 성능 비교
**목표**
- 스레드 풀의 스레드를 이용하기 때문에 스레드를 생성하는 비용이 없어 응답 속도 향상 기대
- 스레드 수가 제한되어 있기 떄문에 많은 서비스 요청이 오더라도 요청은 성공하지 못하지만 서버가 종료되지 않는다 (부하테스트)
- 
