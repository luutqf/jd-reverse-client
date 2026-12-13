package com.jd.stat.common.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * 集合包装器（原混淆类 {@code com.jd.stat.common.utils.CollectionWrapper}，139 行，implements Collection&lt;T&gt;）。
 *
 * <p>把任意 Collection 包装为可链式变换的集合：
 * <ul>
 *   <li>{@link #AesCipher(CollectionUtils.a)}：映射（map）为新 CollectionWrapper；</li>
 *   <li>其余方法全部委托内部 Collection（add/remove/contains/iterator/forEach/stream…）。</li>
 * </ul>
 *
 * <p>被 {@link CollectionUtils#AesCipher(Object[])} 用于把数组转为集合，再链式 map。
 *
 * <p>可读化说明：原字段 field24593 已语义化。
 */
public class CollectionWrapper<T> implements Collection<T> {

    /** 内部集合（原 field24593）。 */
    private final Collection<T> delegate;

    public CollectionWrapper(Collection<T> delegate) {
        this.delegate = delegate;
    }

    /** 映射（原方法 AesCipher(CollectionUtils.a)）。 */
    public <V> CollectionWrapper<V> AesCipher(CollectionUtils.Mapper<T, V> mapper) {
        return AesCipher(mapper, null);
    }

    /** 映射（原方法 AesCipher(CollectionUtils.a,Collection)）。 */
    public <V> CollectionWrapper<V> AesCipher(CollectionUtils.Mapper<T, V> mapper,
                                       Collection<V> target) {
        return new CollectionWrapper<>(
                CollectionUtils.a(this.delegate, mapper, target));
    }

    @Override
    public boolean add(T value) {
        return this.delegate.add(value);
    }

    @Override
    public boolean addAll(@NonNull Collection<? extends T> values) {
        return this.delegate.addAll(values);
    }

    @Override
    public void clear() {
        this.delegate.clear();
    }

    @Override
    public boolean contains(@Nullable Object obj) {
        return this.delegate.contains(obj);
    }

    @Override
    public boolean containsAll(@NonNull Collection<?> values) {
        return this.delegate.containsAll(values);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        return this.delegate.equals(obj);
    }

    @Override
    public void forEach(@NonNull Consumer<? super T> action) {
        this.delegate.forEach(action);
    }

    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override
    public boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override
    public Iterator<T> iterator() {
        return this.delegate.iterator();
    }

    @Override
    public Stream<T> parallelStream() {
        return this.delegate.parallelStream();
    }

    @Override
    public boolean remove(@Nullable Object obj) {
        return this.delegate.remove(obj);
    }

    @Override
    public boolean removeAll(@NonNull Collection<?> values) {
        return this.delegate.removeAll(values);
    }

    @Override
    public boolean removeIf(@NonNull Predicate<? super T> filter) {
        return this.delegate.removeIf(filter);
    }

    @Override
    public boolean retainAll(@NonNull Collection<?> values) {
        return this.delegate.retainAll(values);
    }

    @Override
    public int size() {
        return this.delegate.size();
    }

    @Override
    public Spliterator<T> spliterator() {
        return this.delegate.spliterator();
    }

    @Override
    public Stream<T> stream() {
        return this.delegate.stream();
    }

    @Override
    public Object[] toArray() {
        return this.delegate.toArray();
    }

    @Override
    public <E> E[] toArray(@NonNull E[] array) {
        return this.delegate.toArray(array);
    }
}
