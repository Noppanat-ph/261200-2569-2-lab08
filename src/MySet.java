import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class MySet<E> implements Set<E>{
    private HashMap<E, Boolean> map = new HashMap<>();

    @Override
    public int size(){
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object object) {
        return map.containsKey(object);
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    @Override
    public boolean add(E element) {
        return map.put(element, true) == null;
    }

    @Override
    public boolean remove(Object object) {
        return map.remove(object) != null;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for(Object object : c){
            if(!contains(object)){
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean changed = false;
        for(E element : c){
            if(add(element)){
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> iterator = iterator();
        while (iterator.hasNext()){
            E current = iterator.next();
            if(!c.contains(current)){
                iterator.remove();
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for(Object object : c){
            if(remove(object)){
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public Object[] toArray() {
        return map.keySet().toArray();
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return map.keySet().toArray(a);
    }

    @Override
    public boolean equals(Object o) {
        return map.keySet().equals(o);
    }

    @Override
    public int hashCode() {
        int h = 0;
        for(E element : this){
           if(element != null){
               h += element.hashCode();
           }
        }
        return h;
    }

    private static class SetComparator<E> implements Comparator<Set<E>>{
        private final Comparator<E> cmp;

        public SetComparator(Comparator<E> cmp){
            this.cmp = cmp;
        }

        @Override
        public int compare(Set<E> set1, Set<E> set2) {
            if(set1.size() != set2.size()){
                return Integer.compare(set1.size(), set2.size());
            }
            List<E> list1 = new ArrayList<>(set1);
            List<E> list2 = new ArrayList<>(set2);
            Collections.sort(list1, cmp);
            Collections.sort(list2, cmp);

            for (int i = 0; i < list1.size(); i++) {
                int result = cmp.compare(list1.get(i), list2.get(i));
                if (result != 0) {
                    return result;
                }
            }
            return 0;
        }

        public static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp) {
            return new SetComparator<>(cmp);
        }
    }
}
