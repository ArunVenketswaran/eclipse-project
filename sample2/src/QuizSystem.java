import java.util.Scanner;
public class QuizSystem{
	int score=0;
	public void StartQuiz() {
		Scanner sc=new Scanner(System.in);
			String[]questions={
				"1.What is a national animal in india?\n a)\n b) cat\n c) Tiger\n d) Lion",
				"2.What is a national bird in india?\n a) crow \n b) dove\n c) parrot\n d) peacock",
				"3.What is a captial of india?\n a) Delhi\n b) Mumbai\n c) chennai\n d) hydrabad",
				"4.who is the prime minister of india? \n a) Narendra modi \n b) rajiv gandhi \n c) vajbai \n d) Nehru",
				"5.what is 2+3?\n a) 4\n b) 5\n c) 8\n d) 9"
			};
			char[]correctAnswers = {'c','d','a','a','b'};
			for(int i =0;i<questions.length;i++) {
				System.out.println(questions[i]);
				System.out.print("Your answer(a/b/c/d):");
				char answer = sc.next().toLowerCase().charAt(0);
				switch(answer) {
				case 'a':
				case 'b':
				case 'c':
				case 'd':
					if(answer==correctAnswers[i]) {
						score++;
						System.out.println("correct!\n");
					}
					else {
						System.out.println("Wrong answer");
					}
					break;
				default:
						System.out.println("Invalid option\n");
						break;
				}
			}
			String result =(score >=3)?"pass":"Fail";
			System.out.println("your final score is:"+ score );
			System.out.println("you"+ result+"the quiz");
			sc.close();
		}
		public static void main(String[]args) {
			QuizSystem quiz = new QuizSystem();
			quiz.StartQuiz();
		}
	}
