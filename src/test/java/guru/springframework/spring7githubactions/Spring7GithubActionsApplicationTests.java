package guru.springframework.spring7githubactions;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class Spring7GithubActionsApplicationTests {

	@Test
	void test1() {
		assertThat(1).isEqualTo(1);
	}

	@Test
	void test2() {
		assertThat(1).isEqualTo(2);
	}

}
