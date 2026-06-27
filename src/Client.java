import java.io.*;
import java.net.Socket;

public class Client {
    static Socket socket;
    public static void main(String[] args) {
        try {
            socket = new Socket("localhost", 50001);
            System.out.println("서버 측과 연결 성공");

            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            String str;
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            while ((str = br.readLine()) != null){
                dos.writeUTF(str);
                dos.flush();
                String received = dis.readUTF();
                System.out.println(received);
            }

            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
