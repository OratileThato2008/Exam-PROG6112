
package productsalesapp;


    public class ProductSales implements IProductSales {
    private final int SALES_LIMIT = 500;

    // Sample to use data
    private int[][] productSales = {
    {300, 150, 700}, // Year 1
    {250, 200, 600}  // Year 2
    };

    @Override
    public int[][] getProductSales() {
    return productSales;}

    @Override
    public int getTotalSales() {
    int total = 0;
    for (int[] year : productSales) {
    for (int sale : year){
    total += sale;}
    }
    return total;}
    

    @Override
    public double getAverageSales() {
    int total = getTotalSales();
    int count = 0;
    for (int[] year : productSales) {
    count += year.length;}
    return (double) total / count;}

    @Override
    public int getSalesOverLimit() {
    int count = 0;
    for (int[] year : productSales) {
    for (int sale : year) {
    if (sale > SALES_LIMIT) count++;}
    }
    return count;}

    @Override
    public int getSalesUnderLimit() {
    int count = 0;
    for (int[] year : productSales) {
    for (int sale : year) {
    if (sale <= SALES_LIMIT) count++;}
        }
    return count;}

    @Override
    public int getProductsProcessed() {
    return productSales.length;
    }
}

    
    
    
    
    
    
    

