import java.util.ArrayList;
import java.util.List;

/**
 * An immutable, mathematical set: every element is contained at most <i>once</i>.
 * <p>
 * Internally the elements are stored in a {@link List}. The list keeps the order in which the
 * elements were added, which is why {@link #toString()} prints them in that order.
 * Mathematically the order of elements does <i>not</i> matter: {1, 2} = {2, 1}.
 * <p>
 * All operations ({@link #union}, {@link #intersect}, {@link #difference}) return a
 * <i>new</i> set - the sets involved are never modified.
 */
public class Set<T> {

    /**
     * The <i>empty set</i> ∅ = {} contains no elements at all.
     */
    public static <T> Set<T> empty() {
        return new Set(List.of());
    }

    /**
     * Same as {@link #empty()}: <code>Set.of()</code> creates ∅.
     */
    public static <T> Set<T> of() {
        return empty();
    }

    /**
     * Creates a set from any {@link Iterable} (e.g. a {@link List}).
     * Duplicates are removed, the first occurrence of an element wins.
     */
    public static <T> Set<T> of(Iterable<T> iterable) {
        var list = new ArrayList<T>();
        for (var e : iterable) {
            if (!list.contains(e)) {
                list.add(e);
            }
        }

        return new Set<>(list);
    }

    /**
     * Creates a set by listing its elements: <code>Set.of(1, 2, 3)</code> is A = {1, 2, 3}.
     * Duplicates are removed: <code>Set.of(1, 1, 2)</code> is {1, 2}.
     */
    public static <T> Set<T> of(T... elements) {
        var list = new ArrayList<T>();
        for (var e : elements) {
            if (!list.contains(e)) {
                list.add(e);
            }
        }

        return new Set<>(list);
    }

    private final List<T> elements;

    // private: a Set can only be created with the factory methods above.
    // This guarantees that the list never contains duplicates.
    private Set(List<T> elements) {
        this.elements = elements;
    }

    /**
     * @return <code>true</code> if this set is ∅.
     */
    public boolean isEmptySet() {
        return elements.isEmpty();
    }

    /**
     * The <i>cardinality</i> |A| is the number of elements in A.
     * <br>
     * <center>|{1, 2, 3}| = 3, |∅| = 0</center>
     */
    public int length() {
        return elements.size();
    }

    /**
     * A is a <i>subset</i> of B if every element of A is also an element of B.
     *
     * <center>A ⊆ B ⇔ ∀x (x ∈ A ⇒ x ∈ B)</center>
     *
     * @return <code>true</code> if A ⊆ B.
     */
    public boolean isSubsetOf(Set other) {
        return elements.stream()
                .allMatch(other.elements::contains);
    }

    /**
     * The <i>union</i> contains all elements that are in A <i>or</i> in B (or in both).
     * <br>
     * <center>A ∪ B = { x | x ∈ A ∨ x ∈ B }</center>
     * <br>
     * Elements contained in both sets appear only once in the result.
     *
     * @return a new set A ∪ B, A and B stay unchanged.
     */
    public Set<T> union(Set<T> other) {
        var unionList = new ArrayList<T>(elements);
        other.elements.stream()
                .filter(e -> !unionList.contains(e))
                .forEach(unionList::add);

        return new Set<>(unionList);
    }

    /**
     * The <i>intersection</i> contains all elements that are in A <i>and</i> in B.
     * <br>
     * <center>A ∩ B = { x | x ∈ A ∧ x ∈ B }</center>
     * <br>
     * If A and B have no common elements (they are <i>disjoint</i>), the result is ∅.
     *
     * @return a new set A ∩ B, A and B stay unchanged.
     */
    public Set<T> intersect(Set<T> other) {
        var intersectingElements = new ArrayList<T>();

        elements.stream()
                .filter(other.elements::contains)
                .forEach(intersectingElements::add);

        return new Set<>(intersectingElements);
    }

    /**
     * The <i>difference</i> contains all elements that are in A but <i>not</i> in B.
     * <br>
     * <center>A \ B = { x | x ∈ A ∧ x ∉ B }</center>
     * <br>
     * Careful: the difference is <i>not</i> commutative, A \ B ≠ B \ A in general.
     *
     * @return a new set A \ B, A and B stay unchanged.
     */
    public Set<T> difference(Set<T> other) {
        var differingElements = new ArrayList<T>();

        elements.stream()
                .filter(e -> !other.elements.contains(e))
                .forEach(differingElements::add);

        return new Set<>(differingElements);
    }

    /**
     * The *power set* 𝒫(A) is the set of *all subsets* of A, including the empty set ∅ and A itself.
     * <br>
     * <center>𝒫(A) = { S | S ⊆ A }</center>
     * <br>
     * A set with n elements has 2<sup>n</sup> subsets: |𝒫(A)| = 2<sup>|A|</sup>
     *
     * @return A `String` describing the power set.
     */
    public String powerSet() {
        var sets = new ArrayList<Set<T>>();
        sets.add(Set.empty());

        elements.stream()
                .forEach(e -> sets.add(Set.of(e)));

        int n = Math.powExact(2, elements.size());

        for (int groupSize = 2; sets.size() < n && elements.size() > groupSize; groupSize++) {
            var subsets = new ArrayList<Set<T>>();

            final int combinations = MathUtil.binominalCoefficient(elements.size(), groupSize);
            for (int startIdx = 0; subsets.size() < combinations && startIdx < elements.size(); startIdx++) {
                subsets(startIdx, groupSize - 1)
                        .stream()
                        .map(Set::of)
                        .forEach(subsets::add);
            }

            sets.addAll(subsets);
        }

        if (!isEmptySet()) {
            sets.add(this);
        }

        return "P(%s)=%s".formatted(this, Set.of(sets));
    }

    /**
     * Helper for {@link #powerSet()}: recursively builds all subsets that start with the element at
     * <code>startIdx</code> and contain <code>size</code> further elements (taken from positions after
     * <code>startIdx</code>, so every combination is generated exactly once).
     */
    private List<List<T>> subsets(int startIdx, int size) {
        final var firstElement = elements.get(startIdx);

        if (size == 0) {
            var list = new ArrayList<T>();
            list.add(firstElement);

            return List.of(list);
        }

        var returningSubsets = new ArrayList<List<T>>();

        for (int x = startIdx + 1; x < elements.size() - size + 1; x++) {
            var subsets = subsets(x, size - 1);
            if (subsets == null) continue;

            subsets.stream()
                    .map(s -> {
                        s.add(0, firstElement);
                        return s;
                    })
                    .forEach(returningSubsets::add);
        }

        return returningSubsets;
    }

    /**
     * Two sets are equal if they contain the same elements.
     * <br>
     * <center>A = B ⇔ A ⊆ B ∧ B ⊆ A</center>
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Set other) {
            return length() == other.length() &&
                    isSubsetOf(other) && other.isSubsetOf(this);
        }

        return false;
    }

    /**
     * Mathematical notation of the set, e.g. <code>{1,2,3}</code> or <code>{}</code> for ∅.
     */
    @Override
    public String toString() {
        var strElements = elements.stream()
                .map(T::toString)
                .toList();

        return "{%s}".formatted(
                String.join(",", strElements)
        );
    }
}
