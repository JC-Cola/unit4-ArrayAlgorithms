import java.util.*;
public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename){
        posts=FileOperator.getStringData(filename);
    }
    public int postsWithLength(int minLength){
        int count = 0;
        // for (int i = 0; i < post.size(); i++){
        //     String post = posts.get(i);
                // count++;
        // }
        for (String p :posts){
            if(p.length() >= minLength) {
                count++;
            }
        }
        return count;
    }
    public ArrayList<String> postsWithHastag(String hashtag){
        ArrayList<String> list = new ArrayList<String>();
        for (String p : posts){
            if(p.contains(hashtag)){
                list.add(p);
            }
        }
        return list;
    }
    public static void main (String[] args) {
        SocialMedia s1 = new SocialMedia("sample1.txt");
        System.out.println(s1.postsWithLength(10));
    }
    
}

