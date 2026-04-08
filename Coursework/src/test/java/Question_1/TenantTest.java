package Question_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class TenantTest {
	@Test
	public void testGetAge() {
		Tenant tenant1 = new Tenant("Alice", "Wonderland", 18, TenantType.STUDENT);
		assertEquals(18, tenant1.getAge());
	}
	@Test
	public void testGetName() {
		Tenant tenant1 = new Tenant("Alice", "Wonderland", 18, TenantType.STUDENT);
		assertEquals("Alice Wonderland", tenant1.getName());
	}
	@Test
	public void testGetType() {
		Tenant tenant1 = new Tenant("Alice", "Wonderland", 18, TenantType.STUDENT);
		assertEquals(TenantType.STUDENT, tenant1.getType());
	}
	@Test
	public void testmissingParameters() {
		try {
			Tenant tenant1 = new Tenant("Alice", "", 0, TenantType.STUDENT);
		    fail("Expected NullPointerException not thrown");
		} catch (NullPointerException e) {

		}
	}
	@Test
	public void testincorrectFormatParameters() {
		try {
			Tenant tenant1 = new Tenant("Alice", "wonderland", 15, TenantType.STUDENT);
		    fail("Expected IllegalArgumentException not thrown");
		} catch (IllegalArgumentException e) {

		}
	}
}
