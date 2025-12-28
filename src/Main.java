void main(){
    List<Integer> nums = List.of(1,2,3,4,5,6);
    List<Integer> list = nums.stream().filter(i-> i % 2 !=0)
            .map(i -> i * 2).collect(Collectors.toList());
    System.out.println(list);
    }