class RightSkip {
    void Right(int a[], int d, int n)
    {
        for (int i = d; i < n; i++)
            skip(a, n);
    }
 
    void skip(int a[], int n)
    {
        int i, tmp;
        tmp = a[0];
        for (i = 0; i < n - 1; i++)
            a[i] = a[i + 1];
        a[n-1] = tmp;
    }
 
    public static void main(String[] args)
    {
        RightSkip r = new RightSkip();
        int a[] = { 1, 2, 3, 4, 5, 6, 7 };
        r.Right(a, 3, 7);
        System.out.print("[");
        for (int i = 0; i < 7; i++)
            System.out.print(a[i] + ",");
        System.out.print("]");
    }
}
 