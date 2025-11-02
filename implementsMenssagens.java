
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class implementsMenssagens implements Menssagens{
    private static ReadWriteLock lock = new ReentrantReadWriteLock();
    private static List<String> menssagens = new ArrayList<>();

    @Override
    public void lerMenssagem() {
        Lock readLock = lock.readLock();
        readLock.lock();
        try {
            for(String m: menssagens){
            System.out.println(m);
        }
        } finally {
            readLock.unlock();
        }
    }

    @Override
    public void enviarMenssagem(String menssagem) {
        Lock writeLock = lock.writeLock();
        writeLock.lock();
        try {
            menssagens.add(menssagem);
        } finally {
            writeLock.unlock();
        }
    }
    
}
