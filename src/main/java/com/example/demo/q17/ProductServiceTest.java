@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repo;

    @InjectMocks
    private ProductService service;

    @Test
    void testGetById() {

        Product p = new Product();
        p.setName("Laptop");

        when(repo.findById(1L))
                .thenReturn(Optional.of(p));

        Product result = service.getById(1L);

        assertEquals("Laptop", result.getName());
    }
}