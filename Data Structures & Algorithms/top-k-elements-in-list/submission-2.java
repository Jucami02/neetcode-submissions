

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // 1. count = {} -> Contar cuántas veces aparece cada número
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        // 2. freq = [[] for i in range(len(nums) + 1)]
        // El índice es la frecuencia (de 0 hasta nums.length)
        List<Integer>[] freq = new ArrayList[nums.length + 1];
        for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }

        // 3. Llenar las cubetas: freq[c].append(n)
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int n = entry.getKey();
            int c = entry.getValue();
            freq[c].add(n);
        }

        // 4. Recorrer desde la frecuencia más alta hacia atrás hasta juntar k elementos
        int[] res = new int[k];
        int index = 0;

        for (int i = freq.length - 1; i > 0; i--) {
            for (int n : freq[i]) {
                res[index] = n;
                index++;
                if (index == k) {
                    return res;
                }
            }
        }

        return res;
    }
}