import java.util.Scanner;
public class encode
{
    String word,new_Word;
    int length;
    void acceptWord()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input:");
        word=sc.nextLine();
        length=word.length();
        new_Word=word;
    }
    void nextVowel()
    {
        for(int i=0;i<length;i++)
        {
            if(word.charAt(i)=='a')
            {
                 new_Word = new_Word.substring(0, i) + 'e' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='e')
            {
                 new_Word = new_Word.substring(0, i) + 'i' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='i')
            {
                 new_Word = new_Word.substring(0, i) + 'o' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='o')
            {
                 new_Word = new_Word.substring(0, i) + 'u' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='u')
            {
                 new_Word = new_Word.substring(0, i) + 'a' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='A')
            {
                 new_Word = new_Word.substring(0, i) + 'E' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='E')
            {
                 new_Word = new_Word.substring(0, i) + 'I' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='I')
            {
                 new_Word = new_Word.substring(0, i) + 'O' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='O')
            {
                 new_Word = new_Word.substring(0, i) + 'U' + new_Word.substring(i + 1);
            }
            else if(word.charAt(i)=='U')
            {
                 new_Word = new_Word.substring(0, i) + 'A' + new_Word.substring(i + 1);
            }
        }
    }
    void display()
    {
        System.out.println("Output: "+new_Word);
    }
    public static void main(String args[])
    {
        encode obj=new encode();
        obj.acceptWord();
        obj.nextVowel();
        obj.display();
    }
}