class Solution {
    public int calPoints(String[] operations) {
        
        List<Integer> scores = new ArrayList<>();

        int total = 0;

        for(String operator: operations){
            if (operator.equals("+")){
                int size = scores.size();

                int sum = scores.get(size - 1) + scores.get(size - 2);
                scores.add(sum);
            } else if (operator.equals("D")){
                int getLastElement = scores.get(scores.size() - 1);
                scores.add(getLastElement * 2);
            }else if (operator.equals("C")){
                scores.remove(scores.size() - 1);
            }else{
                scores.add(Integer.parseInt(operator));
            }
        }

        for(int score: scores){
            total += score;
        }

        return total;
    }
}