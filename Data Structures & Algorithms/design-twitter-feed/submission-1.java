class Twitter {

    HashMap<Integer, List<Tweet>> tweetMap;
    HashMap<Integer, Set<Integer>> friendMap;
    int count;
    public Twitter() {
        tweetMap = new HashMap<>();
        friendMap = new HashMap<>();
        count = 1;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        int[] t = new int[]{count, tweetId};
        Tweet tweet = new Tweet(tweetId, count);
        count++;
        tweetMap.get(userId).add(tweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {

        friendMap.putIfAbsent(userId, new HashSet<>());
        PriorityQueue<Tweet> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a.count, b.count));
        Set<Integer> friends = friendMap.get(userId);
        friends.add(userId);

        for(int friendId : friends){
            List<Tweet> tweets = tweetMap.get(friendId);
            if(tweets == null){
                continue;
            }
            
            for(Tweet tweet : tweets){
                if(minHeap.size() < 10){
                    minHeap.add(tweet);
                }
                else if(minHeap.peek().count < tweet.count) {
                    minHeap.poll();
                    minHeap.add(tweet);
                }
            }

        }
        friends.remove(userId);

        List<Integer> out = new ArrayList<>();
        int size = minHeap.size();
        for(int i = 0; i < size; i++){
            out.add(minHeap.poll().id);
        }

        Collections.reverse(out);
        return out;
    }
    
    public void follow(int followerId, int followeeId) {
        friendMap.putIfAbsent(followerId, new HashSet<>());
        friendMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        friendMap.putIfAbsent(followerId, new HashSet<>());
        friendMap.get(followerId).remove(followeeId);
    }

}

public class Tweet{
    int id;
    int count;

    public Tweet(int id, int count){
        this.id = id;
        this.count = count;
    }
}
