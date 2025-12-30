package a06.e1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.UnaryOperator;

public class FluentParserFactoryImpl implements FluentParserFactory {

    private class GenericFluentParser<T> implements FluentParser<T> {

        private final Iterator<T> iterator;

        private GenericFluentParser(final Iterator<T> iterator) {
            this.iterator = iterator;
        }

        @Override
        public FluentParser<T> accept(T value) {
            T expectedValue = iterator.next();
            if (!value.equals(expectedValue)) {
                throw new IllegalStateException("Expected: " + expectedValue + " Passed: " + value);
            }
            return this;
        }
        
    }

    @Override
    public FluentParser<Integer> naturals() {
        return new GenericFluentParser<>(naturalsIterator());
    }

    private Iterator<Integer> naturalsIterator() {
        return new Iterator<Integer>() {

            private int currentValue = -1;

            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public Integer next() {
                currentValue++;
                return currentValue;
            }
            
        };
    } 

    @Override
    public FluentParser<List<Integer>> incrementalNaturalLists() {
        return new GenericFluentParser<>(naturalListsIterator());
    }

    private Iterator<List<Integer>> naturalListsIterator() {
        return new Iterator<List<Integer>>() {

            private List<Integer> nextList = List.of();

            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public List<Integer> next() {
                final List<Integer> currentList = new ArrayList<>(nextList);
                nextList = new ArrayList<>(currentList);
                nextList.add(currentList.size() > 0 ? currentList.getLast() + 1 : 0);
                return currentList;
            }
            
        };
    }

    @Override
    public FluentParser<Integer> repetitiveIncrementalNaturals() {
        return new GenericFluentParser<>(repetitiveIncNaturalsIterator());
    }

    private Iterator<Integer> repetitiveIncNaturalsIterator() {
        return new Iterator<Integer>() {

            private Iterator<Integer> innerIterator = naturalsIterator();
            private int resetValue = 0; 

            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public Integer next() {
                final int currentValue = innerIterator.next();
                if (currentValue == resetValue) {
                    innerIterator = naturalsIterator();
                    resetValue++;
                }
                return currentValue;
            }
            
        };
    }

    @Override
    public FluentParser<String> repetitiveIncrementalStrings(String s) {
        return new GenericFluentParser<>(repetitiveIncStringsIterator(s));
    }

    private Iterator<String> repetitiveIncStringsIterator(final String s) {
        return new Iterator<String>() {

            private final Iterator<Integer> innerIterator = repetitiveIncNaturalsIterator();

            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public String next() {
                return s.repeat(innerIterator.next() + 1);
            }
            
        };
    }

    @Override
    public FluentParser<Pair<Integer, List<String>>> incrementalPairs(int i0, UnaryOperator<Integer> op, String s) {
        return new GenericFluentParser<>(incrementalPairsIterator(i0, op, s));
    }

    private Iterator<Pair<Integer, List<String>>> incrementalPairsIterator(final int i0, final UnaryOperator<Integer> op, final String s) {
        return new Iterator<Pair<Integer,List<String>>>() {

            private int nextValue = i0;

            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public Pair<Integer, List<String>> next() {
                final int currentValue = nextValue;
                nextValue = op.apply(currentValue);
                final List<String> resultList = new ArrayList<>();
                for (int i = 0; i < currentValue; i++) {
                    resultList.add(s);
                }
                return new Pair<Integer,List<String>>(currentValue, resultList);
            }
            
        };
    }

}
