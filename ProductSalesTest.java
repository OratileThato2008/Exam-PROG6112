import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import productsalesapp.ProductSales;

public class ProductSalesTest {
    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        ProductSales ps = new ProductSales();
        assertEquals(2, ps.getSalesOverLimit());
    }

    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        ProductSales ps = new ProductSales();
        assertEquals(4, ps.getSalesUnderLimit());
    }
}

