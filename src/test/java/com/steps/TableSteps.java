package com.steps;

import com.page_objects.practice.TablesPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;

public class TableSteps {
    private final TestContext context;

    public TableSteps(TestContext context) {
        this.context = context;
    }

    @Then("the employees table contains exactly:")
    public void theEmployeesTableContainsExactly(List<Map<String, String>> expectedRows) {
        Assertions.assertEquals(expectedRows, context.page(TablesPage::new).rows());
    }

    @Then("the {string} of {string} is {string}")
    public void theColumnOfRowIs(String column, String name, String expected) {
        Assertions.assertEquals(expected, context.page(TablesPage::new).cell(name, column));
    }

    @Then("{int} employees work in {string}")
    public void employeesWorkIn(int expected, String department) {
        long actual = context.page(TablesPage::new).rows().stream()
                .filter(row -> department.equals(row.get("Department")))
                .count();
        Assertions.assertEquals(expected, actual);
    }
}
