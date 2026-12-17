import java.util.*;
public class SocialMedia {
    private ArrayList<String> posts;
    public SocialMedia(String filename){
        posts=fileOperator.getStringData(filename);

    }
    public int postsWithLength(int minLength){
        int ans=0;
        for(int i=0;i<posts.size();i++){
            if(posts.get(i).length()>=minLength){
                ans++;
            }
        }
        // for(String i:posts){
        //     if(i.length()>=minLength){
        //         ans++;
        //     }
        // }
        return ans;
    }
    public String toString(){
        return "Social Media";
    }
    public ArrayList<String> postsWithHashtag(String hashtag){
        ArrayList<String> list=new ArrayList<>();
        for(String p:posts){
            if(p.contains(hashtag)){
                list.add(p);
            }
        }
        return list;
    }   public static void main(String[] args) {
        
        SocialMedia s1=new SocialMedia("sample1.txt");
        SocialMedia s2=new SocialMedia("sample2.txt");
        System.out.println("=== TESTING SAMPLE1.TXT ===");
        System.out.println(s1.postsWithLength(50));
        System.out.println(s1.postsWithLength(70));
        System.out.println(s1.postsWithHashtag("#Java"));
        System.out.println("=== TESTING SAMPLE2.TXT ===");
        System.out.println(s2.postsWithLength(80));
        System.out.println(s2.postsWithHashtag("#Marvel"));
        System.out.println(s2.postsWithHashtag("#Endgame"));
        System.out.println(s1);
        System.out.println(s2);

    }
}

/*
SocialMedia
__________________________
- posts : ArrayList<String>
_______________________________________
+ SocialMedia(filename : String) 1pts
+ postsWithLength(minLength : int) : int 2pt
+ postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
+ main(args : String[]) : void 5pts
______________________________________________________
postsWithLength(minLength: int): int
Find the hashtag that is min  certain length
postsWithHashtag(hashtag: String): ArrayList<String>  
Find all posts that contain a specific hashtag.


2-Download sample1.txt and sample2.txt. 1 pts
3-Create main method in SocialMedia class to run   5 pts
// Test with sample1.txt (programming posts)
System.out.println("=== TESTING SAMPLE1.TXT ===");
// Test postsWithLength 50  then 70 
/ Test postsWithHashtag Java

// Test with sample1.txt (programming posts)
System.out.println("=== TESTING SAMPLE2.TXT ===");
// Test postsWithLength 80 
/ Test postsWithHashtag Marvel/ Test postsWithHashtag EndgameHype


4-Attach the screenshot of running main method.
5-Push it to Github and attach screenshot of update
*/