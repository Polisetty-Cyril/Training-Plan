class pair <A, B>{
    private A first;
    private B second;

    public pair(A first, B second){
        this.first = first;
        this.second = second;
    }

    public A getFirst(){
        return first;
    }

    public B getSecond(){
        return second;
    }

    public void printPair(){
        System.out.println("First: " + first + ", Second: " + second);
    }
}
