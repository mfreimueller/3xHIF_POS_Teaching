import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Every test follows the same structure (<i>Arrange - Act - Assert</i>):
 * <ol>
 *     <li><b>Arrange</b>: create the sets we need.</li>
 *     <li><b>Act</b>: call the method under test.</li>
 *     <li><b>Assert</b>: compare the result with what we expect mathematically.</li>
 * </ol>
 * Good tests do not only check the "normal" case, but also the <i>edge cases</i>:
 * the empty set ∅, a set combined with itself, sets without common elements, ...
 * <p>
 * Tip: many tests compare sets via {@link Set#toString()} (e.g. <code>"{1,2,3}"</code>).
 * This also checks the order of the elements, which our implementation keeps stable.
 * </p>
 * NOTE: Yes, I did use an agent to generate me approx. 75% of the test cases. But only after
 *  making sure that my test cases run as expected. The new tests primarily cover edge
 *  cases etc.
 */
class SetTest {

    // ------------------------------------------------------------------
    // Creating sets: Set.of(...), Set.empty()
    // ------------------------------------------------------------------

    @Test
    void ensureThatLengthOfEmptySetIsZero() {
        assertThat(Set.empty()).extracting(Set::length).isEqualTo(0);
    }

    @Test
    void ensureThatEmptySetIsIdentifiedAsEmpty() {
        assertThat(Set.empty().isEmptySet()).isTrue();
        assertThat(Set.of().isEmptySet()).isTrue();
    }

    @Test
    void ensureThatSetWithElementsIsNotEmpty() {
        assertThat(Set.of(1).isEmptySet()).isFalse();
    }

    @Test
    void ensureThatSetOfWithoutArgumentsIsTheEmptySet() {
        // Set.of() and Set.empty() are two ways to write ∅
        assertThat(Set.of()).isEqualTo(Set.empty());
    }

    @Test
    void ensureThatSetFactoryMethodFiltersOutDuplicates() {
        assertThat(Set.of(1, 2, 2, 2)).extracting(Set::length).isEqualTo(2);
    }

    @Test
    void ensureThatDuplicatesKeepTheFirstOccurrence() {
        // {2, 1, 2} = {2, 1} - the second 2 is dropped
        assertThat(Set.of(2, 1, 2)).hasToString("{2,1}");
    }

    @Test
    void ensureThatSetCanBeCreatedFromAnIterable() {
        var set = Set.of(List.of(1, 2, 2, 3));

        assertThat(set).hasToString("{1,2,3}");
    }

    @Test
    void ensureThatLengthOfSetIsCorrectlyIdentified() {
        var set = Set.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        assertThat(set).extracting(Set::length).isEqualTo(10);
    }

    @Test
    void ensureThatSetWorksWithOtherTypesThanInteger() {
        // Set<T> is generic - it must work for any type, not only numbers
        var set = Set.of("a", "b", "a");

        assertThat(set).hasToString("{a,b}");
        assertThat(set.length()).isEqualTo(2);
    }

    // ------------------------------------------------------------------
    // toString()
    // ------------------------------------------------------------------

    @Test
    void ensureThatEmptySetIsPrintedAsEmptyBraces() {
        assertThat(Set.empty()).hasToString("{}");
    }

    @Test
    void ensureThatElementsArePrintedInInsertionOrder() {
        assertThat(Set.of(3, 1, 2)).hasToString("{3,1,2}");
    }

    // ------------------------------------------------------------------
    // equals(): A = B ⇔ A ⊆ B ∧ B ⊆ A
    // ------------------------------------------------------------------

    @Test
    void ensureThatSetIsEqualToItself() {
        var a = Set.of(1, 2);
        var b = Set.of(1, 2);

        assertThat(a.equals(b)).isTrue();
    }

    @Test
    void ensureThatSetsWithDifferentElementsAreNotEqual() {
        assertThat(Set.of(1, 2)).isNotEqualTo(Set.of(1, 3));
    }

    @Test
    void ensureThatSetsWithDifferentLengthAreNotEqual() {
        assertThat(Set.of(1, 2)).isNotEqualTo(Set.of(1, 2, 3));
    }

    @Test
    void ensureThatSetIsNotEqualToNullOrOtherTypes() {
        var set = Set.of(1, 2);

        assertThat(set.equals(null)).isFalse();
        assertThat(set.equals(List.of(1, 2))).isFalse();
    }

    @Test
    void ensureThatOrderOfElementsDoesNotMatterForEquality() {
        assertThat(Set.of(1, 2)).isEqualTo(Set.of(2, 1));
    }

    // ------------------------------------------------------------------
    // isSubset(): A ⊆ B ⇔ ∀x (x ∈ A ⇒ x ∈ B)
    // ------------------------------------------------------------------

    @Test
    void ensureThatSubsetIsCorrectlyIdentified() {
        var a = Set.of(1, 2, 3);
        var b = Set.of(2, 3);

        var subset = b.isSubsetOf(a);
        assertThat(subset).isTrue();
    }

    @Test
    void ensureThatTwoDistinctSetsAreNotSubsets() {
        var a = Set.of(1, 2, 3);
        var b = Set.of(3, 4);

        var subset = b.isSubsetOf(a);
        assertThat(subset).isFalse();
    }

    @Test
    void ensureThatTheEmptySetIsAlwaysASubset() {
        var a = Set.of(1, 2, 3);

        var subset = Set.empty().isSubsetOf(a);
        assertThat(subset).isTrue();
    }

    @Test
    void ensureThatEverySetIsASubsetOfItself() {
        // A ⊆ A for every set A
        var a = Set.of(1, 2, 3);

        assertThat(a.isSubsetOf(a)).isTrue();
    }

    @Test
    void ensureThatTheEmptySetIsASubsetOfItself() {
        // ∅ ⊆ ∅
        assertThat(Set.empty().isSubsetOf(Set.empty())).isTrue();
    }

    @Test
    void ensureThatNonEmptySetIsNotASubsetOfTheEmptySet() {
        // ∅ has no elements, so no element of A can be in ∅
        assertThat(Set.of(1).isSubsetOf(Set.empty())).isFalse();
    }

    @Test
    void ensureThatSubsetRelationIsNotSymmetric() {
        // {2,3} ⊆ {1,2,3}, but {1,2,3} ⊄ {2,3}
        var a = Set.of(1, 2, 3);
        var b = Set.of(2, 3);

        assertThat(b.isSubsetOf(a)).isTrue();
        assertThat(a.isSubsetOf(b)).isFalse();
    }

    @Test
    void ensureThatSubsetIgnoresOrderOfElements() {
        assertThat(Set.of(3, 1).isSubsetOf(Set.of(1, 2, 3))).isTrue();
    }

    // ------------------------------------------------------------------
    // union(): A ∪ B = { x | x ∈ A ∨ x ∈ B }
    // ------------------------------------------------------------------

    @Test
    void ensureThatUnionContainsElementsOfBothSets() {
        var union = Set.of(1, 2, 3).union(Set.of(3, 4));

        // 3 is in both sets, but appears only once in the result
        assertThat(union).hasToString("{1,2,3,4}");
    }

    @Test
    void ensureThatUnionWithEmptySetIsTheSetItself() {
        // A ∪ ∅ = A
        var a = Set.of(1, 2, 3);

        assertThat(a.union(Set.empty())).isEqualTo(a);
        assertThat(Set.<Integer>empty().union(a)).isEqualTo(a);
    }

    @Test
    void ensureThatUnionWithItselfIsTheSetItself() {
        // A ∪ A = A
        var a = Set.of(1, 2, 3);

        assertThat(a.union(a)).isEqualTo(a);
    }

    @Test
    void ensureThatUnionIsCommutative() {
        // A ∪ B = B ∪ A
        // The order of the elements differs ({1,2,3} vs. {3,1,2}), so we cannot use equals (yet).
        // Instead, we use the definition of equality: A = B ⇔ A ⊆ B ∧ B ⊆ A
        var a = Set.of(1, 2);
        var b = Set.of(2, 3);

        var ab = a.union(b);
        var ba = b.union(a);

        assertThat(ab.equals(ba)).isTrue();
    }

    @Test
    void ensureThatBothSetsAreSubsetsOfTheirUnion() {
        // A ⊆ A ∪ B and B ⊆ A ∪ B
        var a = Set.of(1, 2);
        var b = Set.of(3, 4);
        var union = a.union(b);

        assertThat(a.isSubsetOf(union)).isTrue();
        assertThat(b.isSubsetOf(union)).isTrue();
    }

    @Test
    void ensureThatUnionDoesNotModifyTheOriginalSets() {
        var a = Set.of(1, 2);
        var b = Set.of(3);

        a.union(b);

        assertThat(a).hasToString("{1,2}");
        assertThat(b).hasToString("{3}");
    }

    // ------------------------------------------------------------------
    // intersect(): A ∩ B = { x | x ∈ A ∧ x ∈ B }
    // ------------------------------------------------------------------

    @Test
    void ensureThatIntersectionContainsOnlyCommonElements() {
        var intersection = Set.of(1, 2, 3).intersect(Set.of(2, 3, 4));

        assertThat(intersection).hasToString("{2,3}");
    }

    @Test
    void ensureThatIntersectionOfDisjointSetsIsEmpty() {
        // disjoint = no common elements
        var intersection = Set.of(1, 2).intersect(Set.of(3, 4));

        assertThat(intersection.isEmptySet()).isTrue();
    }

    @Test
    void ensureThatIntersectionWithEmptySetIsEmpty() {
        // A ∩ ∅ = ∅
        var a = Set.of(1, 2, 3);

        assertThat(a.intersect(Set.empty()).isEmptySet()).isTrue();
        assertThat(Set.<Integer>empty().intersect(a).isEmptySet()).isTrue();
    }

    @Test
    void ensureThatIntersectionWithItselfIsTheSetItself() {
        // A ∩ A = A
        var a = Set.of(1, 2, 3);

        assertThat(a.intersect(a)).isEqualTo(a);
    }

    @Test
    void ensureThatIntersectionIsCommutative() {
        // A ∩ B = B ∩ A (see ensureThatUnionIsCommutative for why we use isSubset)
        var a = Set.of(1, 2, 3);
        var b = Set.of(3, 2, 5);

        var ab = a.intersect(b);
        var ba = b.intersect(a);

        assertThat(ab.isSubsetOf(ba)).isTrue();
        assertThat(ba.isSubsetOf(ab)).isTrue();
    }

    @Test
    void ensureThatIntersectionIsASubsetOfBothSets() {
        // A ∩ B ⊆ A and A ∩ B ⊆ B
        var a = Set.of(1, 2, 3);
        var b = Set.of(2, 3, 4);
        var intersection = a.intersect(b);

        assertThat(intersection.isSubsetOf(a)).isTrue();
        assertThat(intersection.isSubsetOf(b)).isTrue();
    }

    @Test
    void ensureThatIntersectionDoesNotModifyTheOriginalSets() {
        var a = Set.of(1, 2);
        var b = Set.of(2, 3);

        a.intersect(b);

        assertThat(a).hasToString("{1,2}");
        assertThat(b).hasToString("{2,3}");
    }

    // ------------------------------------------------------------------
    // difference(): A \ B = { x | x ∈ A ∧ x ∉ B }
    // ------------------------------------------------------------------

    @Test
    void ensureThatDifferenceRemovesElementsOfOtherSet() {
        var difference = Set.of(1, 2, 3).difference(Set.of(2, 4));

        // 4 is not in A, so there is nothing to remove for it
        assertThat(difference).hasToString("{1,3}");
    }

    @Test
    void ensureThatDifferenceIsNotCommutative() {
        // A \ B ≠ B \ A
        var a = Set.of(1, 2, 3);
        var b = Set.of(2, 3, 4);

        assertThat(a.difference(b)).hasToString("{1}");
        assertThat(b.difference(a)).hasToString("{4}");
    }

    @Test
    void ensureThatDifferenceWithEmptySetIsTheSetItself() {
        // A \ ∅ = A
        var a = Set.of(1, 2, 3);

        assertThat(a.difference(Set.empty())).isEqualTo(a);
    }

    @Test
    void ensureThatDifferenceOfEmptySetIsEmpty() {
        // ∅ \ A = ∅
        assertThat(Set.<Integer>empty().difference(Set.of(1, 2)).isEmptySet()).isTrue();
    }

    @Test
    void ensureThatDifferenceWithItselfIsEmpty() {
        // A \ A = ∅
        var a = Set.of(1, 2, 3);

        assertThat(a.difference(a).isEmptySet()).isTrue();
    }

    @Test
    void ensureThatDifferenceOfDisjointSetsIsTheFirstSet() {
        // if A ∩ B = ∅, then A \ B = A
        var a = Set.of(1, 2);

        assertThat(a.difference(Set.of(3, 4))).isEqualTo(a);
    }

    @Test
    void ensureThatDifferenceDoesNotModifyTheOriginalSets() {
        var a = Set.of(1, 2);
        var b = Set.of(2);

        a.difference(b);

        assertThat(a).hasToString("{1,2}");
        assertThat(b).hasToString("{2}");
    }

    // ------------------------------------------------------------------
    // Chaining operations (evaluated from left to right)
    // ------------------------------------------------------------------

    @Test
    void ensureThatOperationsCanBeChained() {
        // ({1,2,3} ∪ {3,4}) ∩ {1,4} = {1,2,3,4} ∩ {1,4} = {1,4}
        var result = Set.of(1, 2, 3)
                .union(Set.of(3, 4))
                .intersect(Set.of(1, 4));

        assertThat(result).hasToString("{1,4}");
    }

    @Test
    void ensureThatDifferenceCanBeExpressedWithUnionAndIntersection() {
        // (A ∪ B) \ (A ∩ B) contains the elements that are in exactly one of both sets
        var a = Set.of(1, 2, 3);
        var b = Set.of(3, 4);

        var result = a.union(b).difference(a.intersect(b));

        assertThat(result).hasToString("{1,2,4}");
    }

    // ------------------------------------------------------------------
    // powerSet(): 𝒫(A) = { S | S ⊆ A }, |𝒫(A)| = 2^|A|
    // ------------------------------------------------------------------

    @Test
    void ensureThatPowerSetOfEmptySetContainsOnlyTheEmptySet() {
        // 𝒫(∅) = {∅} - this set is NOT empty, it contains one element: ∅
        assertThat(Set.empty().powerSet()).isEqualTo("P({})={{}}");
    }

    @Test
    void ensureThatPowerSetIsCreatedForSetOfLength1() {
        assertThat(Set.of(1).powerSet()).isEqualTo("P({1})={{},{1}}");
    }

    @Test
    void ensureThatPowerSetIsCreatedForSetOfLength2() {
        var set = Set.of(1, 2);
        var powerSet = set.powerSet();

        assertThat(powerSet).isEqualTo("P({1,2})={{},{1},{2},{1,2}}");
    }

    @Test
    void ensureThatPowerSetIsCreatedForSetOfLength3() {
        var set = Set.of(1, 2, 3);
        var powerSet = set.powerSet();

        assertThat(powerSet).isEqualTo("P({1,2,3})={{},{1},{2},{3},{1,2},{1,3},{2,3},{1,2,3}}");
    }

    @Test
    void ensureThatPowerSetIsCreatedForSetOfLength4() {
        var set = Set.of(1, 2, 3, 4);
        var powerSet = set.powerSet();

        assertThat(powerSet).isEqualTo("P({1,2,3,4})={{},{1},{2},{3},{4},{1,2},{1,3},{1,4},{2,3},{2,4},{3,4},{1,2,3},{1,2,4},{1,3,4},{2,3,4},{1,2,3,4}}");
    }

    @Test
    void ensureThatPowerSetIsCreatedForSetOfLength5() {
        // 2^5 = 32 subsets: 1 + 5 + 10 + 10 + 5 + 1 (see binomial coefficients in MathUtil)
        var powerSet = Set.of(1, 2, 3, 4, 5).powerSet();

        assertThat(powerSet).isEqualTo("P({1,2,3,4,5})={{},{1},{2},{3},{4},{5},"
                + "{1,2},{1,3},{1,4},{1,5},{2,3},{2,4},{2,5},{3,4},{3,5},{4,5},"
                + "{1,2,3},{1,2,4},{1,2,5},{1,3,4},{1,3,5},{1,4,5},{2,3,4},{2,3,5},{2,4,5},{3,4,5},"
                + "{1,2,3,4},{1,2,3,5},{1,2,4,5},{1,3,4,5},{2,3,4,5},"
                + "{1,2,3,4,5}}");
    }

    @Test
    void ensureThatPowerSetWorksWithStrings() {
        assertThat(Set.of("a", "b").powerSet()).isEqualTo("P({a,b})={{},{a},{b},{a,b}}");
    }
}
