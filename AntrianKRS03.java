public class AntrianKRS03 {
    Mahasiswa03[] data;
    int front;
    int rear;
    int size;
    int max;
    int jumlahProses;

    public AntrianKRS03(int n) {
        max = n;
        data = new Mahasiswa03[max];
        size = 0;
        front = -1;
        rear = -1;
        jumlahProses = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    public void tambahAntrian(Mahasiswa03 dt) {
        if (isFull()) {
            System.out.println("Antrian penuh");
        } else {
            if (isEmpty()) {
                front = rear = 0;
            } else {
                rear++;
            }
            data[rear] = dt;
            size++;
        }
    }

    public void prosesAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else if (size < 2) {
            System.out.println("Antrian kurang dari 2");
        } else if (jumlahProses >= 30) {
            System.out.println("Batas proses sudah 30");
        } else {
            System.out.println("Memproses 2 mahasiswa:");

            for (int i = 0; i < 2; i++) {
                data[front].tampilkanData();
                front++;
                size--;
                jumlahProses++;
            }

            if (size == 0) {
                front = rear = -1;
            }
        }
    }

    public void tampilDepan() {
        if (!isEmpty()) {
            System.out.println("Antrian terdepan:");
            data[front].tampilkanData();
        } else {
            System.out.println("Antrian kosong");
        }
    }

    public void tampilSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            for (int i = front; i <= rear; i++) {
                data[i].tampilkanData();
                System.out.println("------------------");
            }
        }
    }

    public void Clear() {
        if (!isEmpty()) {
            front = rear = -1;
            size = 0;
            System.out.println("Antrian dikosongkan");
        } else {
            System.out.println("Antrian masih kosong");
        }
    }

    public void tampil2Depan() {
        if (size < 2) {
            System.out.println("Antrian kurang dari 2");
        } else {
            System.out.println("2 Antrian terdepan:");
            data[front].tampilkanData();
            data[front + 1].tampilkanData();
        }
    }

    public void tampilAkhir() {
        if (!isEmpty()) {
            System.out.println("Antrian paling belakang:");
            data[rear].tampilkanData();
        } else {
            System.out.println("Antrian kosong");
        }
    }

    public int getJumlahAntrian() {
        return size;
    }

    public int getJumlahDiproses() {
        return jumlahProses;
    }

    public int getSisaBelumDiproses() {
        return 30 - jumlahProses;
    }
}