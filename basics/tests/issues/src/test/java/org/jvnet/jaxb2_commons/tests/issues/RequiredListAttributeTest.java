package org.jvnet.jaxb2_commons.tests.issues;

import java.util.Collections;

import org.junit.Assert;
import org.junit.Test;

public class RequiredListAttributeTest {

    @Test
    public void equalsComparesTheListOfTheOtherObject() {
        final IssueRequiredListAttributeType unset = new IssueRequiredListAttributeType();
        final IssueRequiredListAttributeType set = new IssueRequiredListAttributeType();
        set.getCodes().add("a");

        Assert.assertNotEquals(unset, set);
        Assert.assertNotEquals(set, unset);
    }

    @Test
    public void equalsDoesNotChangeTheOtherObject() {
        final IssueRequiredListAttributeType unset = new IssueRequiredListAttributeType();
        final IssueRequiredListAttributeType set = new IssueRequiredListAttributeType();
        set.getCodes().add("a");

        Assert.assertFalse(set.equals(unset));
        Assert.assertNull(unset.codes);
    }

    @Test
    public void unsetListDoesNotEqualEmptyList() {
        // Since #576 an empty required list is set (it marshals as codes=""), so it differs from an unset one,
        // as hashCode already treats it.
        final IssueRequiredListAttributeType unset = new IssueRequiredListAttributeType();
        final IssueRequiredListAttributeType empty = new IssueRequiredListAttributeType();
        empty.getCodes();

        Assert.assertNotEquals(unset, empty);
        Assert.assertNotEquals(empty, unset);
    }

    @Test
    public void mergeFromReadsTheListsOfLeftAndRight() {
        final IssueRequiredListAttributeType left = new IssueRequiredListAttributeType();
        final IssueRequiredListAttributeType right = new IssueRequiredListAttributeType();
        right.getCodes().add("a");
        final IssueRequiredListAttributeType merged = new IssueRequiredListAttributeType();

        merged.mergeFrom(left, right);

        Assert.assertEquals(Collections.singletonList("a"), merged.codes);
    }
}
