package emp;

public class Trainer {
	public static void main (String [] args) {
		JavaTrainer J = new JavaTrainer();
		AptiTrainer A = new AptiTrainer();
		TesterTrainer T = new TesterTrainer();
		System.out.println();
		J.teach();
		System.out.println();
		A.teach();
		System.out.println();
		T.teach();


	}
		void teach() {
			System.out.println("Traine teches us");
		}
	}
	class JavaTrainer extends Trainer {
		void teach () {
			System.out.println("Java Traine teaches us");
		}
	}
	class  AptiTrainer extends Trainer {
		void teach () {
			System.out.println("Apti Traine teaches us");
		}
    }
	class TesterTrainer extends Trainer {
		void tech () {
			System.out.println("Tester Traine teaches us");
		}
	}
