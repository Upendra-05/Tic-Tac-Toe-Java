package tictactoe;

import java.util.Scanner;

public class TicTacToe {
		
	static char[][] board = {
			{' ',' ',' '},
			{' ',' ',' '},
			{' ',' ',' '}
	};
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		char currentPlayer = 'X';
		boolean gameEnded = false;
		
		System.out.println("Welcome to Tic Tac Toe!!");
		printBoard();
		
		while(!gameEnded)
		{
			System.out.println("Player "+currentPlayer+", enter row and col :");
			int row = sc.nextInt();
			int col = sc.nextInt();
			
			if(row < 0 || row > 2 || col < 0 || col > 2 )
			{
				System.out.println("Invalid input. Please enter the row and col between 0 and 2");
				continue;
			}
			if(board[row][col] == ' ')
			{
				board[row][col] = currentPlayer;
				printBoard();
				
				if(checkWin(currentPlayer))
				{
					System.out.println("Player"+ currentPlayer +" win!!");
					gameEnded = true;
				}
				else if(isBoardFull())
				{
					System.out.println("It's draw!!");
					gameEnded = true;
				}
				else
				{
					currentPlayer = (currentPlayer== 'X')? 'O':'X';
				}
			}
			else
			{
				System.out.println("Cell already occupied. please try again!!");
			}
		}
		sc.close();
	}
	
	//Print Tic Tac Toe board
	static void printBoard()
	{
		System.out.println();
		for(int i=0;i<3;i++)
		{
			System.out.println(" "+board[i][0]+" | "+board[i][1]+" | "+board[i][2]);
			if(i<2)
				System.out.println("---+---+---");
		}
		System.out.println();
	}
	
	//check if player is won
	static boolean checkWin(char player)
	{
		for(int i=0;i<3;i++)
		{
			if(board[i][0]==player && board[i][1]==player && board[i][2]==player)
				return true;
			if(board[0][i]==player && board[1][i]==player && board[2][i]==player)
				return true;
		}
		if(board[0][0]==player && board[1][1]==player && board[2][2]==player)
			return true;
		if(board[0][2]==player && board[1][1]==player && board[2][0]==player)
			return true;
		return false;
	}
	
	//check if the board is full
	static boolean isBoardFull()
	{
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(board[i][j]==' ')
					return false;
			}
		}
		return true;
	}

}
