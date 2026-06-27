import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ClientHandler implements Runnable{
    private Socket socket;

    public ClientHandler(Socket socket){
        this.socket = socket;
    }

    @Override
    public  void run(){
        try(
                DataInputStream dis = new DataInputStream(socket.getInputStream());
                DataOutputStream dos = new DataOutputStream(socket.getOutputStream()))
        {
            InetSocketAddress isa = (InetSocketAddress) socket.getRemoteSocketAddress();
            System.out.println("[연결됨] " + isa.getHostString());

            while (true) {
                String received = dis.readUTF(); // 클라이언트 종료 시 여기서 Exception 발생
                System.out.println("받은 메시지: " + received);

                dos.writeUTF("서버 수신 완료: " + received);
                dos.flush();
            }

        } catch (EOFException e) {
            System.out.println("[알림] 클라이언트가 접속을 종료했습니다.");
        } catch (IOException e) {
            System.err.println("[에러] 통신 중 오류 발생: " + e.getMessage());
        }

    }

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(50001)) { // 자동 해제를 위해 try-with-resources 권장
            System.out.println("[서버 시작] 포트 50001에서 대기 중...");

            while (true) {
                Socket socket = serverSocket.accept();

                // 1. 실행할 로직(Runnable) 생성
                ClientHandler myhandler = new ClientHandler(socket);

                // 2. 새로운 실무자(Thread)에게 로직을 맡기고 시작!
                Thread thread = new Thread(myhandler);
                thread.start();
            }
        } catch (IOException e) {
            System.err.println("[서버 에러] " + e.getMessage());
        }
    }
}
