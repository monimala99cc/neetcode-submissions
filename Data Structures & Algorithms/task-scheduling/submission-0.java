class Solution {
    public int leastInterval(char[] tasks, int n) {

        Map<Character, Integer> fre_map= new HashMap<>();

        Queue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        Deque<int[]> q = new ArrayDeque<>();

        int fq=0;
        int time=0;

        for (char task : tasks) {
            fre_map.put(task, fre_map.getOrDefault(task, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : fre_map.entrySet()){

            maxHeap.offer(entry.getValue());

        }

        while (!maxHeap.isEmpty() || !q.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                int cnt = maxHeap.poll() - 1;
                if (cnt > 0) {
                    q.add(new int[]{cnt, time + n});
                }
            }

            if (!q.isEmpty() && q.peek()[1] == time) {
                maxHeap.add(q.poll()[0]);
            }
        }

       
        return time;

        }
    }

