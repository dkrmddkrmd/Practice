import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

public class ServerSocket extends Thread{
    Socket socket;

    public void run(){
        InetSocketAddress isa = (InetSocketAddress) socket.getRemoteSocketAddress();
        System.out.println("클라이언트 " + isa.getHostString() + " 와 연결했습니다.");

        try {
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            while (true){
                String received = dis.readUTF();
                System.out.println(received);
                String alarm = "서버 측에서 메시지를 받았습니다.\n";
                dos.writeUTF(alarm);
                dos.flush();
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
