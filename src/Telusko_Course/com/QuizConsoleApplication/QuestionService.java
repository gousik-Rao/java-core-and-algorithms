package com.QuizConsoleApplication;

import java.util.Scanner;

public class QuestionService {
	
	Question[] questions = new Question[5];
	Scanner s = new Scanner(System.in);
	String userOption[] = new String[5];
	int score = 0;

	
	public QuestionService() {
		questions[0] = new Question(1, "Who is the next president of USA ?", "Biden", "Kamala Harris", "Donald Trump", "Deadpool", "Donald Trump");
		questions[1] = new Question(2, "Size of int in Java ?", "4", "009", "21", "5", "4");
		questions[2] = new Question(3, "Who invented Java ?", "Ryan Gosling", "James Cameroon", "James Gosling", "RDJ", "Ryan Gosling");
		questions[3] = new Question(4, "Name of recently launched Space Telescope ?", "James Webb", "Hubble", "Dribble", "Fengal", "James Webb");
		questions[4] = new Question(5, "Distance between earth and the moon ?", "3_00_000 km/s", "30_000 km/s", "9_00_000 km/s", "3_00_000 miles/s", "3_00_000 km/s");
	
	}
	
	public void playQuiz() {
		int i = 0;
		for(Question q : questions) {
			System.out.println("\n" + q.getId() + "." + q.getQuestion());
			
			System.out.println(q.getOption1());
			System.out.println(q.getOption2());
			System.out.println(q.getOption3());
			System.out.println(q.getOption4());
			
			
			System.out.print("\nEnter Answer: ");
			userOption[i++] =  s.nextLine();
		}
		
		for(String s : userOption) {System.out.println(s);}
	}
	
	public void printScore() {		
		for(int idx = 0; idx < questions.length; idx++) {
			
			String actualAnswer = questions[idx].getAnswer();
			
			if(userOption[idx].equals(actualAnswer)) {
				score++;
			}
		}
		System.out.println("Your Score: " + score);
	}
}
